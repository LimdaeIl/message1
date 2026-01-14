package com.book.sse.notification.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "notifications_v1")
@Entity
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "notification_id")
    private Long id;

    private Long userId;

    private String type;

    private String title;

    private String message;

    private LocalDateTime createdAt;

    private LocalDateTime readAt;

    private Notification(
            Long userId,
            String type,
            String title,
            String message) {
        this.userId = userId;
        this.type = type;
        this.title = title;
        this.message = message;
        this.createdAt = LocalDateTime.now();
        this.readAt = null;
    }

    public static Notification create(
            Long userId,
            String type,
            String title,
            String message) {
        return new Notification(userId, type, title, message);
    }

    public void markedRead() {
        this.readAt = LocalDateTime.now();
    }






}
