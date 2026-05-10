package com.example.lectureapp.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    // Важно: называем именно так
    private boolean enabled = false;

    private LocalDateTime createdAt = LocalDateTime.now();

    // Добавляем геттер вручную, если Lombok капризничает с boolean
    public boolean getEnabled() {
        return this.enabled;
    }
}
