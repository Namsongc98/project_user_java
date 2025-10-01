package com.example.project_manage.entity;

import com.example.project_manage.Enum.ProjectPriority;
import com.example.project_manage.Enum.ProjectStatus;
import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import lombok.*;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "projects")
public class Project extends BaseEntity {

    @Column(nullable = false)
    private String name;

    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, columnDefinition = "varchar(20) default 'PLANNING'")
    private ProjectStatus status =ProjectStatus.PLANNING;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, columnDefinition = "varchar(20) default 'MEDIUM'")
    private ProjectPriority priority = ProjectPriority.MEDIUM;

    private LocalDateTime startDate;
    private LocalDateTime endDate;

    private Integer tasksCount;
    private Integer completedTasks;

    // 1-N Member
    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Member> members;

    // 1-N Task
    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Task> tasks;

    // 1-N Invitation
    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Invitation> invitations;
}