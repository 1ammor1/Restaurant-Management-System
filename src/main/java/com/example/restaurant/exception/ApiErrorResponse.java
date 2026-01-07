package com.example.restaurant.exception;

import java.time.LocalDateTime;
import java.util.Map;

public class ApiErrorResponse {

    private Map<String, String> message;
    private int status;
    private LocalDateTime timestamp;

    public ApiErrorResponse(Map<String, String> message, int status) {
        this.message = message;
        this.status = status;
        this.timestamp = LocalDateTime.now();
    }

    public Map<String, String> getMessage() {
        return message;
    }

    public int getStatus() {
        return status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
