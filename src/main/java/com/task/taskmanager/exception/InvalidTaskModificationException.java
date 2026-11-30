package com.task.taskmanager.exception;

public class InvalidTaskModificationException extends RuntimeException {
    public InvalidTaskModificationException(String message) {
        super(message);
    }
}
