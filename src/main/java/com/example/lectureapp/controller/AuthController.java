package com.example.lectureapp.controller;

import com.example.lectureapp.entity.EmailVerificationToken;
import com.example.lectureapp.entity.User;
import com.example.lectureapp.repository.EmailVerificationTokenRepository;
import com.example.lectureapp.repository.UserRepository;
import com.example.lectureapp.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;
    private final EmailVerificationTokenRepository tokenRepository;
    private final UserRepository userRepository;

    @PostMapping("/register")
    public String register(@RequestBody User user) {
        userService.register(user);
        return "Успешно! Ссылка в консоли IDEA.";
    }

    @GetMapping("/verify")
    public String verify(@RequestParam String token) {
        EmailVerificationToken vToken = tokenRepository.findByToken(token)
                .orElseThrow(() -> new RuntimeException("Токен не найден"));

        if (vToken.getExpiryDate().isBefore(LocalDateTime.now())) {
            return "Срок ссылки истек! Запросите новую через /resend-verify";
        }

        User user = vToken.getUser();
        user.setEnabled(true);
        userRepository.save(user);
        vToken.setUsed(true);
        tokenRepository.save(vToken);
        return "Account activated!";
    }

    // НОВЫЙ МЕТОД ПО ЗАДАНИЮ
    @PostMapping("/resend-verify")
    public String resendVerify(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        userService.resendVerificationToken(email);
        return "Новая ссылка отправлена! Проверьте консоль.";
    }
}