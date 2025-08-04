package com.ft.aidoctor;

import com.ft.aidoctor.assistant.Assistant;
import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.service.AiServices;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class AiServviceTest {
    @Autowired
    private QwenChatModel qwenChatModel;
    @Autowired
    private Assistant assistant;
    @Test
    public void testAiAssitant() {
        Assistant assistant = AiServices.create(Assistant.class, qwenChatModel);
        String chat = assistant.chat("你好");
        System.out.println(chat);
    }
    @Test
    public void testAiAssitant2() {
        String chat = assistant.chat("你好");
        System.out.println(chat);
    }
}
