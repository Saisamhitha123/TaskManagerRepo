package com.notification.domain;


import jakarta.persistence.*;

@Entity

@Table(schema = "Task")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long taskId;





}
