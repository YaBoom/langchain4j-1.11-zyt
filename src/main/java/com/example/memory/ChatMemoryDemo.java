package com.example.memory;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.memory.chat.ChatMemory;
import dev.langchain4j.memory.chat.store.InMemoryChatMemoryStore;

/**
 * ChatMemory set() 方法示例
 * 
 * 1.11.0 新增的 set() 方法，用于手动修改对话历史
 */
public class ChatMemoryDemo {
    
    public static void main(String[] args) {
        // 1.11.0 需要使用 InMemoryChatMemoryStore 才支持 set()
        InMemoryChatMemoryStore store = InMemoryChatMemoryStore.builder().build();
        
        ChatMemory chatMemory = ChatMemory.builder()
            .store(store)
            .maxMessages(10)
            .build();
        
        // 添加消息
        chatMemory.add(new UserMessage("原始消息内容"));
        System.out.println("添加后：" + chatMemory.messages());
        
        // 1.11.0 新增：修改第 0 条消息
        chatMemory.set(0, new UserMessage("修改后的内容"));
        System.out.println("修改后：" + chatMemory.messages());
    }
}