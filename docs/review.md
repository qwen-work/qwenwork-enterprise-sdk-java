# Java SDK 交付与 Review

## 交付范围

本仓库与 TypeScript 仓库并列，初始版本为 0.1.0。现有初始提交与 GitLab origin 配置已保留。本次修改留在工作区供 Review，没有另行提交、推送或发布包。

| 项目 | 基线 |
|---|---|
| TypeScript commit | `9e0723642ae1d3fd965851b9881c65bd48461987` |
| 服务契约 commit | `5a99a8752751f4bc42f71ceaf45bf2127bf236b8` |
| 公开操作 | 341，Admin 与 App 合计 |
| 组件 schema | 521，来自 7 个服务 schema |
| 运行环境 | Java 17+，Maven 3.9+ |
| 包标识 | `com.qwenwork:qwenwork-enterprise:0.1.0` |

原始 OpenAPI、选择清单、资源映射、normalized schema、运行时操作元数据和 SHA-256 摘要均在本仓库。生成、测试与运行不依赖父目录或相邻 checkout。显式同步新基线的维护脚本例外。

## 已完成的验证

- 10 个 JUnit 测试；其中一个循环调用 341 个生成方法；另有 2 个契约检查。
- 每个公开方法均经本地模拟 HTTP 服务执行，核对 HTTP method、路径及编码，响应按契约样本返回；流式方法实际消费 SSE。
- 行为回归覆盖凭据与错误、重试边界、流协议或取消/超时。操作覆盖率代表生成方法可调用，不能推导为每种参数组合、业务权限或错误分支均已验证。
- 生成漂移、fixtures 漂移和快照摘要检查；原生构建和独立消费者检查见本次交付记录。
- 对外系统未执行写入；未把任何真实密钥复制到新仓库。

## API 与实现选择

阻塞式 JDK HttpClient；每个操作独立 Request builder；Response.data 为 JsonNode，可通过 Response.as 转为 Models 模型。三个 SDK 保持资源分组、路径和协议字段一致，按语言习惯表达方法、参数、响应与错误；不追求 JavaScript Promise/withResponse 语法等价。

Java API 使用阻塞请求。线程中断可取消请求头等待与重试等待；响应体总超时由定时关闭连接实现。客户端 close 会释放活跃响应。模型保留 map 扩展能力；复杂 union 采用 Object 或 map 表示，保留原始 JsonNode 供应用自行细分。

所有请求支持 JSON / 二进制或契约声明的 multipart。签名上传与业务 API 分离认证，上传辅助方法使用内存中的 bytes。SSE 保留未知事件，Native 流要求终止帧，Managed 流允许正常 EOF。订阅结束不等于服务端会话完成。

## Review 入口

| 文件 | 关注点 |
|---|---|
| `openapi/baseline.json` | 基线与摘要 |
| `scripts/generate.py` | 原生资源、请求和模型生成 |
| `scripts/sync_baseline.py` | 显式固定 commit 的契约更新 |
| `scripts/generate_fixtures.py` | 从 schema 派生的 wire 样本 |
| `scripts/ci.py` | CI 核心逻辑和本地复验入口 |
| `docs/usage.md` / `examples/` | 调用、构建和取消语义 |
| `tests/cases.json` | 全操作覆盖的样本数据 |

## 验证边界

本次完成源码、模拟服务、构建与安装验证；没有执行真实企业服务的认证联调，也没有验证线上数据权限、服务版本差异或包注册表发布。生产集成应使用独立测试凭据和数据验证，不能把模拟测试结果表述为生产验证。

Python/Go 无第三方运行时依赖；Java 依赖 pom.xml 固定的 Jackson。CI 配置已落盘，本次执行的是本地同等检查；GitLab CI 与 GitHub Actions 均已配置，尚未触发远程流水线。

本机验证环境：macOS arm64，Python 3.13.3、Go 1.27.0、JDK 25.0.2；Java 编译目标为 release 17。最低版本由项目配置和 CI 声明，本机没有逐一运行最低版本环境。

## 产物验证（2026-12-08）

- `mvn -B -ntp test package` 通过，生成二进制和源码 JAR。
- 独立目录只复制二进制 JAR 与 Jackson 依赖，示例使用 `javac --release 17` 编译并运行成功。
- 本地产物：`target/qwenwork-enterprise-0.1.0.jar`、`target/qwenwork-enterprise-0.1.0-sources.jar`。

复验入口为 `python3 scripts/verify_package.py`，CI 会在原生测试和构建后执行。三个仓库的生成、fixture 与摘要检查均通过。原 TypeScript 仓库工作区保持干净。
