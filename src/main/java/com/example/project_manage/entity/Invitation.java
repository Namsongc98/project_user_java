package com.example.project_manage.entity;

import com.example.project_manage.Enum.InvitationRole;
import com.example.project_manage.Enum.InvitationStatus;
import com.example.project_manage.Enum.UserRole;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "invitations")
public class Invitation extends BaseEntity {

    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, columnDefinition = "varchar(20) default 'USER'")
    private UserRole role = UserRole.USER;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, columnDefinition = "varchar(20) default 'PENDING'")
    private InvitationStatus status = InvitationStatus.PENDING;;

    private LocalDateTime invitedAt;
    private LocalDateTime expiresAt;

    private String message;
    private String token;

    // N-1 User (người mời)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "invited_by", nullable = false)
    @JsonIgnore
    private User invitedBy;

    // N-1 Project
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    @JsonIgnore
    private Project project;
}
