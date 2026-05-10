package com.example.lectureapp.repository;

import com.example.lectureapp.entity.EmailVerificationToken;
import com.example.lectureapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

public interface EmailVerificationTokenRepository extends JpaRepository<EmailVerificationToken, Long> {

    Optional<EmailVerificationToken> findByToken(String token);

    // Аннотации обязательны для корректной работы удаления в JPA
    @Modifying
    @Transactional
    void deleteByUser(User user);
}