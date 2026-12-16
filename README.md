# QwenWork Enterprise Java SDK

QwenWork Enterprise 的 Java SDK。在应用中创建 AI 会话、调用企业智能体、读取流式事件、上传文件，以及管理企业资源。提供请求 builder、自动分页和可关闭的事件流。

[使用示例](examples/) · [API 操作列表](docs/operations.md)

## 安装

支持 Java 17+，使用 JDK HttpClient 和 Jackson。使用 Maven 3.9+ 将源码构建并安装到本地 Maven 仓库：

```sh
git clone https://github.com/qwen-work/qwenwork-enterprise-sdk-java.git
cd qwenwork-enterprise-sdk-java
mvn -DskipTests install
```

然后在应用的 `pom.xml` 中添加依赖，Maven 会同时引入所需的 Jackson 组件：

```xml
<dependency>
  <groupId>com.qwenwork</groupId>
  <artifactId>qwenwork-enterprise</artifactId>
  <version>0.1.0</version>
</dependency>
```

## 选择客户端并准备凭据

| 客户端 | 适用场景 | 认证凭据 |
| --- | --- | --- |
| `QwenWorkApp` | 用户会话、企业智能体、文件、定时任务 | 用户 Access Token |
| `QwenWorkAdmin` | 用户、部门、应用等企业管理 | 企业 API Key |

从企业管理员或应用认证流程获取企业 API 地址和凭据。可访问的资源由凭据权限决定；Admin API Key 应保留在服务端。

`baseUrl` 填写 HTTPS origin，例如 `https://your-api.example`，不包含 API 路径或查询参数。本地开发允许 loopback 地址使用 HTTP。以下示例读取环境变量：

```sh
export QWENWORK_BASE_URL="https://your-api.example"
export QWENWORK_ACCESS_TOKEN="your-user-access-token"
# 使用 Admin 客户端时设置：
export QWENWORK_OPENAPI_API_KEY="your-server-api-key"
```

## 创建智能体会话

```java
import com.qwenwork.enterprise.*;
import java.util.List;

public class Example {
    public static void main(String[] args) throws Exception {
        try (var app = new QwenWorkApp(
                System.getenv("QWENWORK_BASE_URL"),
                System.getenv("QWENWORK_ACCESS_TOKEN"))) {
            var agents = app.agents().list(
                new AppAgentsResource.AppAgentsListRequest().withLimit(20L)
            ).data().path("data");
            if (agents.isEmpty()) throw new IllegalStateException("没有可用的智能体");
            var agent = agents.get(0);

            var body = new Models.ManagedSessions_CreateRequest()
                .withAgent(new Models.ManagedSessions_AgentReference()
                    .withType("agent").withId(agent.path("id").asText())
                    .withVersion(agent.path("version").asLong()))
                .withInitialEvents(List.of(new Models.ManagedSessions_InitialEvent()
                    .withType("user.message")
                    .withContent(List.of(new Models.ManagedSessions_TextBlock()
                        .withType("text").withText("帮我制定一份项目计划")))));
            var session = app.sessions().create(
                new AppSessionsResource.AppSessionsCreateRequest().body(body)
            ).data();
            String sessionId = session.path("id").asText();
            System.out.println(sessionId + " " + session.path("status").asText());
        }
    }
}
```

`app.agents()` 和 `app.sessions()` 使用 SDK 支持的 Claude Managed Agents 兼容 API，请求发送到你的 QwenWork 企业地址。SDK 自动提供协议版本 Header，Agent loop 在平台执行。

首条消息已随创建请求提交，响应表示任务已受理，不代表执行完成。省略 `initial_events` 可创建空闲会话。后续片段放在上面的 `try` 块中，复用 `app`、`agent` 和 `sessionId`。发送后续消息：

```java
app.sessions().events().send(
    new AppSessionsEventsResource.AppSessionsEventsSendRequest()
        .withSessionId(sessionId)
        .body(new Models.ManagedSessions_SendRequest().withEvents(List.of(
            new Models.ManagedSessions_InputEvent().withType("user.message")
                .withContent(List.of(new Models.ManagedSessions_TextBlock()
                    .withType("text").withText("补充交付时间安排")))
        )))
);
```

动态凭据可使用 `new QwenWorkApp(baseUrl, tokenSupplier)`，其中 `tokenSupplier` 是应用提供的 `Supplier<String>`。SDK 不负责申请或刷新 Token，401/403 不会触发身份切换。

## 读取流式事件

```java
try (var stream = app.sessions().events().stream(
        new AppSessionsEventsResource.AppSessionsEventsStreamRequest()
            .withSessionId(sessionId))) {
    EventStream.Event frame;
    while ((frame = stream.next()) != null) {
        System.out.println(frame.event() + " " + frame.data());
    }
    String checkpoint = stream.lastEventId;
    System.out.println("恢复检查点：" + checkpoint);
}
```

未知事件类型会被保留。保存 `stream.lastEventId`，通过 `new RequestOptions().lastEventId(checkpoint)` 重新订阅；该检查点与事件数据中的 `id` 不同。处理完事件再继续读取，按事件 ID 去重，并保存检查点。`RequestOptions.idleTimeout` 控制流无数据等待时间，默认 120 秒。

SDK 不会自动重连或重发消息。关闭流只结束订阅，不会取消服务端任务。`next()` 返回 `null` 表示订阅结束，需要结合会话状态和事件判断任务结果。历史事件使用 `app.sessions().events().list(...)`。

## 使用 QwenWork 原生协议

Java 的 `native` 是保留字，原生协议入口为 `app.native_().sessions()`，提供会话、Prompt、回合、文件和产物 API：

```java
var nativeSession = app.native_().sessions().create(
    new AppNativeSessionsResource.AppNativeSessionsCreateRequest()
        .body(new Models.Sessions_CreateSessionRequest()
            .withAgentId(agent.path("id").asText())
            .withInitialPrompt(new Models.Sessions_InitialPrompt().withText("总结本周进展")))
).data();
System.out.println(nativeSession.path("session_id").asText());
```

`agent_id` 可选，`initial_prompt` 必填并在环境准备好后自动执行。后续消息使用 `app.native_().sessions().prompts().create(...)`。原生流入口为 `app.native_().sessions().events().stream(...)`；它的事件 ID 检查点与 Managed Agents 检查点不能混用。

## 上传文件

补充导入 `java.nio.charset.StandardCharsets` 和 `java.time.Duration`：

```java
var file = app.drive().uploadFile(
    "项目笔记".getBytes(StandardCharsets.UTF_8),
    "/docs/notes.txt",
    "text/plain",
    new RequestOptions().idempotencyKey("unique-key-for-this-upload")
        .timeout(Duration.ofSeconds(120))
);
System.out.println(file.path("path").asText());
```

传入文件内容 `byte[]`；本地文件可通过 `Files.readAllBytes(Path.of("notes.txt"))` 读取。路径是用户虚拟云盘中的绝对路径。每次逻辑上传使用独立幂等键，重试同一次上传时保留原键。

辅助方法依次创建上传会话、上传内容并完成登记，不包含自动分片和断点续传。失败时，`UploadError.stage` 和 `UploadError.uploadSessionId` 提供失败阶段及已知会话 ID。

## 管理调用与分页

```java
try (var admin = new QwenWorkAdmin(
        System.getenv("QWENWORK_BASE_URL"),
        System.getenv("QWENWORK_OPENAPI_API_KEY"))) {
    var page = admin.users().list(
        new AdminUsersResource.AdminUsersListRequest().withPage(1L).withPageSize(20L)
    );
    System.out.println(page.data());

    admin.users().iterate(
        new AdminUsersResource.AdminUsersListRequest().withPageSize(50L),
        new RequestOptions(),
        user -> {
            System.out.println(user);
            return true;
        }
    );
}
```

`list` 读取单页，`iterate` 按需请求后续页；回调返回 `false` 停止分页。App 的 Agent、会话和历史事件列表也提供分页迭代。

## 请求选项与错误处理

每个操作接收专用 Request，可再传入 `RequestOptions`。使用请求和模型的 builder 设置字段，协议字段保持 `page_size`、`initial_prompt` 等名称。`Response.data()` 返回 Jackson `JsonNode`；`Response.as(Model.class)` 可转换为模型。模型保留 map 扩展能力，使用 `put` 可传入未知字段或显式 `null`。

`Response` 还提供 `status()`、`headers()`、`requestId()` 和 `raw()`；二进制内容通过 `raw()` 读取。补充导入 `java.time.Duration` 后处理 API 错误：

```java
try {
    var result = app.sessions().list(
        new AppSessionsResource.AppSessionsListRequest().withLimit(20L),
        new RequestOptions().timeout(Duration.ofSeconds(15)).maxRetries(1)
    );
    System.out.println(result.data());
    System.out.println(result.requestId());
} catch (APIError error) {
    System.err.println(error.status + " " + error.code + " " + error.requestId);
    throw error;
}
```

默认总请求超时 30 秒，符合重试条件的请求最多重试两次。非幂等写入、认证错误和业务冲突不会自动重试；需要幂等键的操作通过 `RequestOptions.idempotencyKey(...)` 传入。

接口采用阻塞调用，方法声明 `IOException` 和 `InterruptedException`。`APIError` 是 `IOException` 的子类，提供 `status`、`code`、`details`、`requestId`、`headers` 和 `body`。线程中断可取消响应头等待及重试等待，响应体读取受总超时限制。使用 try-with-resources 关闭客户端和事件流。

## 帮助

更多方法见 [API 操作列表](docs/operations.md)。反馈问题请提交 [Issue](https://github.com/qwen-work/qwenwork-enterprise-sdk-java/issues)，附上 SDK 版本、请求 ID 和去除凭据后的复现代码。

本项目采用 [Apache License, Version 2.0](LICENSE)。
