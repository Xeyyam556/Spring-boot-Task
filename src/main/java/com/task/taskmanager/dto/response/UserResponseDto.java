package com.task.taskmanager.dto.response;

import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UserResponseDto {
    private Integer id;
    private String username;
    private String password;
    private String email;
    private String first_name;
    private String last_name;
    private boolean enabled;
}
