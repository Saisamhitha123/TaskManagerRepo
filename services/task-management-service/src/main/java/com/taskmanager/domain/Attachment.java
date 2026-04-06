package com.taskmanager.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
public class Attachment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;

    private String fileUrl;   // S3 URL

    private String contentType; // image/png, application/pdf

    private Long fileSize;

    @Enumerated(EnumType.STRING)
    private AttachmentType type;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="comment_id")
    private Comment commentsList;



    private LocalDateTime uploadedAt;
}
