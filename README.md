# LangChain4j 1.11.0 升级示例项目

> ⚠️ **实验性项目** - 代码仅供参考，生产环境使用需谨慎

演示从 LangChain4j 0.x 升级到 1.11.0 的完整过程。

## 📝 文章记录

详细升级踩坑记录：
- [知乎文章：LangChain4j 1.11.0 升级实录](https://zhuanlan.zhihu.com/p/xxx)

## 🚀 快速开始

### 环境要求

- Java 21+
- Maven 3.8+
- OpenAI API Key

### 安装依赖

```bash
mvn clean install
```

### 运行示例

```bash
# 设置环境变量
export OPENAI_API_KEY=your_key_here

# 运行主程序
mvn exec:java -Dexec.mainClass="com.example.Main"
```

## 📁 项目结构

```
.
├── pom.xml                              # Maven 配置（1.11.0 版本）
├── README.md                            # 本文件
└── src/main/java/com/example/
    ├── Main.java                        # 入口程序
    ├── agentic/
    │   ├── AgenticDemo.java             # 新 Agentic API 示例
    │   └── SupervisorDemo.java          # Supervisor 多 Agent 示例
    ├── memory/
    │   └── ChatMemoryDemo.java          # ChatMemory set() 方法示例
    ├── mcp/
    │   └── McpDemo.java                 # MCP HeaderProvider + Listeners
    ├── observability/
    │   └── ObservabilityDemo.java       # ToolExecutionListener 示例
    └── streaming/
        └── StreamingCancelDemo.java     # Streaming 取消功能示例
```

## 📋 升级要点

### 1. 包结构变化

| 旧位置 (0.x) | 新位置 (1.11.0) |
|-------------|----------------|
| `dev.langchain4j.service.AiServices` | `dev.langchain4j.agentic.AiServices` |
| `dev.langchain4j.memory.ChatMemory` | `dev.langchain4j.memory.chat.ChatMemory` |
| `dev.langchain4j.agent.Agent` | `dev.langchain4j.agentic.Agent` |

### 2. Agentic API 重写

旧写法（已废弃）：
```java
Agent agent = Agent.builder()
    .chatLanguageModel(model)
    .tools(List.of(tool1, tool2))
    .build();
```

新写法（1.11.0）：
```java
Agent agent = Agent.builder()
    .id("weather-agent")
    .chatModel(model)
    .toolProvider(toolProvider)
    .build();
```

### 3. MCP HeaderProvider

```java
McpClient client = McpClient.builder()
    .transport(McpTransport.STDIO)
    .headerProvider(() -> Map.of("X-Context", "value"))
    .listener(new McpClientListener() {
        @Override
        public void onConnect() {
            System.out.println("连接成功");
        }
    })
    .build();
```

### 4. ChatMemory set() 方法

```java
ChatMemoryStore store = InMemoryChatMemoryStore.builder().build();
ChatMemory chatMemory = ChatMemory.builder()
    .store(store)
    .build();

// 1.11.0 新增
chatMemory.set(0, new UserMessage("修改后的内容"));
```

### 5. Streaming 取消

```java
CancellationToken cancellationToken = new CancellationToken();

streamingChatModel.generate(
    "提示词",
    handler,
    cancellationToken  // 传入取消令牌
);

// 取消
cancellationToken.cancel();
```

## ⚠️ 已知问题

1. **Agentic API 还在实验阶段** - 未来版本可能有 Breaking Change
2. **ChatMemory set() 不是所有实现都支持** - 需使用 InMemoryChatMemoryStore
3. **MCP Listeners 注意线程安全** - 回调可能在多线程环境下执行

## 📋 TODO

- [ ] 补充更多 Agentic 使用场景
- [ ] 添加完整的单元测试
- [ ] 性能基准测试
- [ ] 与 Spring Boot 集成示例
- [ ] 与 Quarkus 集成示例

## 🛠️ 技术栈

- Java 21
- LangChain4j 1.11.0
- OpenAI GPT-4o

## 📄 License

MIT License

## 🤝 贡献

欢迎提交 Issue 和 PR！

这是一个实验性项目，主要目的是记录升级过程。