package com.example.lectureapp.service;

import com.example.lectureapp.entity.EmailVerificationToken;
import com.example.lectureapp.entity.User;
import com.example.lectureapp.repository.EmailVerificationTokenRepository;
import com.example.lectureapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final EmailVerificationTokenRepository tokenRepository;
    private final EmailService emailService;

    @Transactional
    public void register(User user) {
        user.setEnabled(false);
        userRepository.save(user);
        sendNewToken(user);
    }

    @Transactional
    public void resendVerificationToken(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        if (user.getEnabled()) {
            throw new RuntimeException("Аккаунт уже активирован");
        }

        // Удаляем старый токен перед созданием нового
        tokenRepository.deleteByUser(user);
        sendNewToken(user);
    }

    private void sendNewToken(User user) {
        String token = UUID.randomUUID().toString();
        EmailVerificationToken vToken = new EmailVerificationToken(token, user);
        tokenRepository.save(vToken);
        emailService.sendVerificationEmail(user, token);
    }
}