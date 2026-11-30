package com.task.taskmanager.exception;

public class UserAlreadyDeletedException extends RuntimeException{
    public UserAlreadyDeletedException(String message) { super(message); }

}
