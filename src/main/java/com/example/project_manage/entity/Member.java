package com.example.project_manage.entity;

import com.example.project_manage.Enum.MemberRole;
import com.example.project_manage.Enum.MemberStatus;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.Set;

import java.time.Instant;
import java.time.LocalDateTime;

@Entity
@Table(name = "members", uniqueConstraints = @UniqueConstraint(columnNames = {"user_id","project_id"}))
@Getter
@Setter
public class Member extends BaseEntity {

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, columnDefinition = "varchar(20) default 'USER'")
    private MemberRole role = MemberRole.USER;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, columnDefinition = "varchar(20) default 'ACTIVE'")
    private MemberStatus status = MemberStatus.ACTIVE;

    private LocalDateTime joinedAt;

    @Column(columnDefinition = "json")
    private String permissions;

    // N-1 User
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnore
    private User user;

    // N-1 Project
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    @JsonIgnore
    private Project project;

    // 1-N Task
    @OneToMany(mappedBy = "assignee", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Task> tasks;
}