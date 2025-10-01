package com.example.project_manage.entity;

import com.example.project_manage.Enum.NotificationCategory;
import com.example.project_manage.Enum.NotificationType;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "notifications")
public class Notification extends BaseEntity {

    private String title;
    private String message;
    private String type;

    @Enumerated(EnumType.STRING)
    private NotificationCategory category;
    private Boolean isRead;
    private String actionUrl;

    @Column(columnDefinition = "json")
    private String metadata;

    // N-1 User
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnore
    private User user;
}