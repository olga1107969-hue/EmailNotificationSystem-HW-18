package com.example.lectureapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync // ОБЯЗАТЕЛЬНО: включает поддержку фоновых задач
public class LectureApplication {
    public static void main(String[] args) {
        SpringApplication.run(LectureApplication.class, args);
    }
}