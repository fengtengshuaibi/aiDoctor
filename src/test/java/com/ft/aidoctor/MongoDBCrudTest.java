package com.ft.aidoctor;

import com.ft.aidoctor.domain.ChatMessages;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;

@SpringBootTest
public class MongoDBCrudTest {
    @Autowired
    private MongoTemplate mongoTemplate;
    @Test
    public void testInsert() {
        ChatMessages chatMessages = new ChatMessages();
        chatMessages.setContent("hello world");
        mongoTemplate.insert(chatMessages);
    }
    //根据id查询文档
    @Test
    public void testFindById() {
        ChatMessages chatMessages = mongoTemplate.findById("68889267f39f5a72a7787211", ChatMessages.class);
        System.out.println(chatMessages.getContent());
    }
    //修改文档
    @Test
    public void testUpdate() {
        Criteria criteria = Criteria.where("_id").is("68889267f39f5a72a7787211");
        Query query = new Query(criteria);
        Update update = new Update();
        update.set("content","新的聊天记录");
        mongoTemplate.upsert(query,update, ChatMessages.class);

    }

    @Test
    public void testDelete() {
        Criteria criteria = Criteria.where("_id").is("68889267f39f5a72a7787211");
        Query query = new Query(criteria);
        mongoTemplate.remove(query, ChatMessages.class);
    }
}
