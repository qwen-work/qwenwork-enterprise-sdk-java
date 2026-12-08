# Java 使用说明

要求 Java 17+、Maven 3.9+。使用 JDK HttpClient 与 Jackson 2.17.2。构建产物包含二进制与源码 JAR。

```java
import com.qwenwork.enterprise.*;

try (var admin = new QwenWorkAdmin("https://enterprise.example", "YOUR_API_KEY")) {
    var request = new AdminUsersResource.AdminUsersListRequest();
    request.query("page", 1).query("page_size", 20);
    Response result = admin.users().list(request);
    System.out.println(result.data());
}

try (var app = new QwenWorkApp("https://enterprise.example", "USER_TOKEN")) {
    var request = new AppSessionsResource.AppSessionsListRequest();
    app.sessions().iterate(request, new RequestOptions(), session -> {
        System.out.println(session);
        return true;
    });
    app.drive().uploadFile("hello".getBytes(java.nio.charset.StandardCharsets.UTF_8),
        "/hello.txt", "text/plain", new RequestOptions().idempotencyKey("upload-1"));
}
```

资源组使用访问方法，例如 app.sessions()。Java 保留字加下划线，例如 app.native_().sessions()。每个操作有专用请求类与类型化 body/参数 builder；也可以通过 Request 的 map 传递精确协议字段和显式 null。Models 内包含 map-backed 模型与类型化 setter；Response.data() 返回 JsonNode，Response.as(Model.class) 可转为模型。

接口使用阻塞式 HTTP。线程中断可取消请求头等待及重试；请求总超时覆盖响应体读取。SSE 用 try-with-resources 关闭，next() 返回 null 表示正常结束；idleTimeout 限制无数据等待。APIError 提供 status/code/details/body/requestId；UploadError 提供 stage/uploadSessionId。

```sh
python3 scripts/generate.py --check
python3 -m unittest discover -s tests -p 'test_contract.py'
mvn -B -ntp test package
```

Maven 坐标为 com.qwenwork:qwenwork-enterprise:0.1.0。远程制品发布应在 Review 完成后另行执行。
