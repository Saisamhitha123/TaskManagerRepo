package com.taskmanager.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "comments")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(nullable = false)
    private String createdBy;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @OneToMany
    private Attachment attachments;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "task_id", nullable = false)
    private Task task;

    // Constructors
    public Comment() {}

    public Comment(String content, String createdBy, Task task) {
        this.content = content;
        this.createdBy = createdBy;
        this.task = task;
        this.createdAt = LocalDateTime.now();
    }

    // Getters & Setters
}