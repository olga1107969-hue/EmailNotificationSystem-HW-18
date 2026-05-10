package com.example.lectureapp.service;

import com.example.lectureapp.entity.User;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Async
    public void sendVerificationEmail(User user, String token) {
        String verifyUrl = "http://localhost:8080/api/auth/verify?token=" + token;

        // HTML шаблон письма с кнопкой (как просил препод)
        String htmlLayout =
                "\n<div style='font-family: sans-serif; border: 2px solid #3498db; padding: 20px; border-radius: 10px; max-width: 500px;'>" +
                        "<h2 style='color: #2c3e50;'>Подтверждение регистрации</h2>" +
                        "<p>Привет, <b>" + user.getUsername() + "</b>! Нажми на кнопку ниже, чтобы активировать аккаунт:</p>" +
                        "<div style='text-align: center; margin: 25px;'>" +
                        "<a href='" + verifyUrl + "' " +
                        "style='background-color: #3498db; color: white; padding: 12px 20px; text-decoration: none; border-radius: 5px; display: inline-block;'>" +
                        "Verify Email</a>" +
                        "</div>" +
                        "<p style='font-size: 12px; color: #7f8c8d;'>Ссылка действительна 24 часа.</p>" +
                        "</div>\n";

        System.out.println("--- НОВОЕ ПИСЬМО ---");
        System.out.println(htmlLayout);
        System.out.println("--- ССЫЛКА ДЛЯ КЛИКА: " + verifyUrl + " ---");
    }
}