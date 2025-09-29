package com.example.project_manage.entity;

import com.example.project_manage.Enum.InvitationRole;
import com.example.project_manage.Enum.InvitationStatus;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "invitations")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class Invitation extends BaseEntity {

    private String email;

    @Enumerated(EnumType.STRING)
    private InvitationRole role = InvitationRole.USER; // invited role

    @Enumerated(EnumType.STRING)
    private InvitationStatus status = InvitationStatus.PENDING;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "invited_by", nullable = false)
    private User invitedBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id")
    private Project project;

    private LocalDateTime invitedAt;
    private LocalDateTime expiresAt;

    @Column(columnDefinition = "TEXT")
    private String message;

    @Column(unique = true)
    private String token;
}
