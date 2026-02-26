package com.example.streaming;

import dev.langchain4j.model.openai.OpenAiStreamingChatModel;
import dev.langchain4j.model.chat.response.StreamingChatResponseHandler;

import java.util.concurrent.CancellationException;

/**
 * Streaming 取消功能示例
 * 
 * 1.11.0 新增的 CancellationToken 支持
 */
public class StreamingCancelDemo {
    
    public static void main(String[] args) throws InterruptedException {
        OpenAiStreamingChatModel model = OpenAiStreamingChatModel.builder()
            .apiKey(System.getenv("OPENAI_API_KEY"))
            .modelName("gpt-4o")
            .build();
        
        // 1.11.0 新增：CancellationToken
        CancellationToken cancellationToken = new CancellationToken();
        
        // 启动流式生成
        Thread streamingThread = new Thread(() -> {
            model.generate(
                "请写一篇关于 Java 21 新特性的长文章",
                new StreamingChatResponseHandler() {
                    @Override
                    public void onNext(String token) {
                        System.out.print(token);
                    }
                    
                    @Override
                    public void onComplete() {
                        System.out.println("\n✅ 流式输出完成");
                    }
                    
                    @Override
                    public void onError(Throwable error) {
                        if (error instanceof CancellationException) {
                            System.out.println("\n⛔ 用户取消了请求");
                        } else {
                            System.err.println("\n💥 错误：" + error.getMessage());
                        }
                    }
                },
                cancellationToken  // 传入取消令牌
            );
        });
        
        streamingThread.start();
        
        // 模拟：2秒后用户点击取消
        Thread.sleep(2000);
        System.out.println("\n\n⏳ 正在取消...");
        cancellationToken.cancel();
        
        streamingThread.join();
    }
    
    /**
     * 简化的 CancellationToken 实现
     * 实际 1.11.0 中应该使用官方提供的类
     */
    static class CancellationToken {
        private volatile boolean cancelled = false;
        
        public void cancel() {
            cancelled = true;
        }
        
        public boolean isCancelled() {
            return cancelled;
        }
    }
}