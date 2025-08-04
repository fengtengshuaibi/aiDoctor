package com.ft.aidoctor;

import com.ft.aidoctor.assistant.Assistant;
import com.ft.aidoctor.assistant.SeperateAssitant;
import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.service.AiServices;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class ChatMemoryTest {
    @Autowired
    private Assistant assistant;
    @Autowired
    private QwenChatModel qwenChatModel;
    @Autowired
    private SeperateAssitant seperateAssitant;
    @Test
    public void testMemory(){
        String chat = assistant.chat("你好，我是小腾");
        System.out.println(chat);
        chat = assistant.chat("我是谁");
        System.out.println(chat);

    }
    @Test
    public void testMemory2(){
        //创建charMemory
        MessageWindowChatMemory messageWindowChatMemory = MessageWindowChatMemory.withMaxMessages(10);
        //创建aiservice
        Assistant assistant1 = AiServices.builder(Assistant.class)
                .chatMemory(messageWindowChatMemory).build();
        String chat = assistant1.chat("你好，我是小腾");
        System.out.println(chat);
        chat = assistant1.chat("我是谁");
        System.out.println(chat);

    }
    @Test
    public void testMemory3(){
        String chat = seperateAssitant.chat(1,"你好，我是小腾");
        System.out.println(chat);
        chat = seperateAssitant.chat(1,"我是谁");
        System.out.println(chat);
        chat = seperateAssitant.chat(2,"我是谁");
        System.out.println(chat);
//        String chat = seperateAssitant.chat(1,"你好，帮我看下明天几号了");
//        System.out.println(chat);
    }
    @Test
    public void testMemory4(){
        String chat = seperateAssitant.chat(1,"23456的平方根是多少");
        System.out.println(chat);
         chat = seperateAssitant.chat(2,"4+9=");
        System.out.println(chat);
    }
}
