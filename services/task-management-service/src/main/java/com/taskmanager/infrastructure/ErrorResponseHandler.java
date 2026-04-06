package com.taskmanager.infrastructure;

import java.time.LocalDateTime;

public class ErrorResponseHandler {

    private String message;
    private int status;
    private String errorCode;
    private LocalDateTime timestamp;

    // constructor
    public ErrorResponseHandler(String message, int status) {
        this.message = message;
        this.status = status;
        this.errorCode = errorCode;
        this.timestamp = LocalDateTime.now();
    }

    // getters
}