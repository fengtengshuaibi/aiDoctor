package com.ft.aidoctor;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@MapperScan("com.ft.aidoctor.mapper")
@SpringBootApplication
public class AiDoctorApp {
    public static void main(String[] args) {
        SpringApplication.run(AiDoctorApp.class, args);
    }
}
