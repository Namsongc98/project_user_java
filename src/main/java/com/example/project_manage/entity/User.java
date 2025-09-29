package com.example.project_manage.entity;

import com.example.project_manage.Enum.UserRole;
import com.example.project_manage.Enum.UserStatus;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.List;

import lombok.*;
import java.time.LocalDateTime;
import java.util.Set;
import com.fasterxml.jackson.annotation.*;

@Entity
@Table(name = "users")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class User extends BaseEntity {

    @Column(nullable=false, unique=true)
    private String email;

    @Column(nullable=false)
    @JsonIgnore
    private String password;

    @Enumerated(EnumType.STRING)
    private UserRole role = UserRole.USER;

    @Enumerated(EnumType.STRING)
    private UserStatus status = UserStatus.PENDING;

    private LocalDateTime lastLogin;

    // OneToOne profile
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY, optional = true)
    private Profile profile;

    // memberships
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<Member> memberships;

    // tasks assigned to this user
    @OneToMany(mappedBy = "assignee", fetch = FetchType.LAZY)
    private Set<Task> tasks;

    // invitations created by this user
    @OneToMany(mappedBy = "invitedBy", fetch = FetchType.LAZY)
    private Set<Invitation> sentInvitations;

    // notifications
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    private Set<Notification> notifications;
}