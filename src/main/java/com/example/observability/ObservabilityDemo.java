package com.example.observability;

import dev.langchain4j.agentic.AiServices;
import dev.langchain4j.model.openai.OpenAiChatModel;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Observability 监听器示例
 * 
 * 1.11.0 新增的工具执行监听功能
 * 注意：需要使用线程安全的集合
 */
public class ObservabilityDemo {
    
    // ⚠️ 注意：Listener 可能在多线程环境下被调用，需要使用线程安全的集合
    static List<ToolLog> logs = new CopyOnWriteArrayList<>();
    
    public static void main(String[] args) {
        OpenAiChatModel model = OpenAiChatModel.builder()
            .apiKey(System.getenv("OPENAI_API_KEY"))
            .modelName("gpt-4o")
            .build();
        
        // 1.11.0 新增：ToolExecutionListener
        Assistant assistant = AiServices.builder(Assistant.class)
            .chatLanguageModel(model)
            .toolExecutionListener((tool, result) -> {
                // 记录工具执行
                logs.add(new ToolLog(tool.name(), result.toString()));
                System.out.println("🛠️ 工具执行：" + tool.name() + " = " + result);
            })
            .build();
        
        System.out.println("Observability 配置完成");
        System.out.println("当前日志数：" + logs.size());
    }
    
    interface Assistant {
        String chat(String message);
    }
    
    static class ToolLog {
        String toolName;
        String result;
        long timestamp;
        
        ToolLog(String toolName, String result) {
            this.toolName = toolName;
            this.result = result;
            this.timestamp = System.currentTimeMillis();
        }
    }
}