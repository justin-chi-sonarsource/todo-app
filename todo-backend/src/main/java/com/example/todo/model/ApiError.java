package com.example.todo.model;

import com.example.todo.exception.TodoNotFoundException;

public class ApiError {

    public static ApiError from(TodoNotFoundException ex) {
        return new ApiError(404, ex.getMessage());
    }

    private int status;
    private String message;

    public ApiError(int status, String message) {
        this.status = status;
        this.message = message;
    }

    public int getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}