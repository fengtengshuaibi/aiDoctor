package com.ft.aidoctor.assistant;

import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;

@AiService(wiringMode = AiServiceWiringMode.EXPLICIT
        ,chatModel = "qwenChatModel"
        ,chatMemory = "chatMemory")
public interface Assistant {
    @UserMessage("你是我的好朋友，请用东北话回答我的问题{{userMessage}}")
    String chat(@V("userMessage") String userMessage);
}
