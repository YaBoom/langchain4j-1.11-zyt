package com.example.mcp;

import dev.langchain4j.mcp.client.McpClient;
import dev.langchain4j.mcp.client.McpClientListener;
import dev.langchain4j.mcp.client.transport.McpTransport;

import java.util.Map;

/**
 * MCP HeaderProvider + Listeners 示例
 * 
 * 1.11.0 MCP 增强功能
 */
public class McpDemo {
    
    public static void main(String[] args) {
        // 1.11.0 新的 MCP Client 构建方式
        McpClient client = McpClient.builder()
            .transport(McpTransport.STDIO)
            // 1.11.0 新增：动态 HeaderProvider
            .headerProvider(() -> Map.of(
                "X-Custom-Context", "my-value",
                "X-Request-ID", java.util.UUID.randomUUID().toString()
            ))
            // 1.11.0 新增：Listeners
            .listener(new McpClientListener() {
                @Override
                public void onConnect() {
                    System.out.println("✅ MCP 连接成功");
                }
                
                @Override
                public void onDisconnect() {
                    System.out.println("❌ MCP 断开连接");
                }
                
                @Override
                public void onError(Throwable error) {
                    System.err.println("💥 MCP 错误：" + error.getMessage());
                }
            })
            .build();
        
        System.out.println("MCP Client 创建成功");
    }
}