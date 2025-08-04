package com.ft.aidoctor.assistant;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;

@AiService(wiringMode = AiServiceWiringMode.EXPLICIT
        ,chatMemoryProvider = "aidoctorChatMemoryProvider"
        ,chatMemory = "chatMemory"
        ,chatModel = "qwenChatModel"
        ,tools = "appointmentTools"
        ,contentRetriever = "contentRetriever")
public interface AiDoctorAgent {
    @SystemMessage(fromResource = "aidoctor-promote.txt")
    String chat(@MemoryId Long memoryId, @UserMessage String userMessage);
}
