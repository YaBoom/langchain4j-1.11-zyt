package com.example.agentic;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.agentic.AgentResult;
import dev.langchain4j.agentic.AgentInvocation;
import dev.langchain4j.model.openai.OpenAiChatModel;

/**
 * 1.11.0 新 Agentic API 示例
 * 
 * 演示新的 Agent 构建和执行方式
 */
public class AgenticDemo {
    
    public static void main(String[] args) {
        // 创建 ChatModel
        OpenAiChatModel model = OpenAiChatModel.builder()
            .apiKey(System.getenv("OPENAI_API_KEY"))
            .modelName("gpt-4o")
            .build();
        
        // 1.11.0 新的 Agent 构建方式
        Agent agent = Agent.builder()
            .id("demo-agent")
            .chatModel(model)
            // .toolProvider(toolProvider)  // 可以设置工具提供者
            .build();
        
        // 1.11.0 新的执行方式
        AgentResult result = agent.execute(
            AgentInvocation.builder()
                .input("你好，请介绍一下 LangChain4j 1.11.0 的新特性")
                .build()
        );
        
        System.out.println("Agent 响应：" + result.output());
    }
}