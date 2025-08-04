package com.ft.aidoctor.assistant;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;

@AiService(wiringMode = AiServiceWiringMode.EXPLICIT
        ,chatMemoryProvider = "myChatMemoryProvider"
        ,chatMemory = "chatMemory"
        ,chatModel = "qwenChatModel"
        ,tools = "cauculateTools")
public interface SeperateAssitant {
    /**
     * 分离聊天记录
     * @param memoryId 聊天id
     * @param userMessage 用户消息
     * @return
     */
    @SystemMessage(fromResource = "mygirlfriend-promote.txt")
    String chat(@MemoryId int memoryId, @UserMessage String userMessage);
}
