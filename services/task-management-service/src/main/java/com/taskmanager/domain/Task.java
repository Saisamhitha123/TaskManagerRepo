package com.taskmanager.domain;


import jakarta.persistence.*;
import org.hibernate.mapping.OneToMany;

import java.util.List;

@Entity

@Table(schema = "Task")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long taskId;

    @OneToMany
    List<Comment> comments;



    private String title;
    private String status;

    @Version
    private Long version;

}
