package com.ft.aidoctor.controller;

import com.ft.aidoctor.domain.ChatForm;
import com.ft.aidoctor.assistant.AiDoctorAgent;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@Tag(name = "智慧医生")
@RestController
@RequestMapping("/aidoctor")
public class AiDoctorController {
    @Autowired
    private AiDoctorAgent aiDoctorAgent;
    @Operation(summary = "对话")
    @PostMapping("/chat")
    public String chat(@RequestBody ChatForm chatForm) {
        return aiDoctorAgent.chat(chatForm.getMemoryId(), chatForm.getContent());
    }

}
