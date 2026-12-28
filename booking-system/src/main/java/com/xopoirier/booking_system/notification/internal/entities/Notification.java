package com.xopoirier.booking_system.notification.internal.entities;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="notifications")
public class Notification {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="notification_id")
    private Long notificationId;

    @Column(name="user_id", nullable=false)
    private Long userID;

    private String title;

    private String message;

    private String type;

    @Column(name="is_read")
    private Boolean isRead;

    @Column(name="created_at")
    private Instant createdAt;

    @Column(name="read_at")
    private Instant ReadAt;
    
}
