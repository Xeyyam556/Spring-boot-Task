package com.task.taskmanager.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateUserRequestDto {

    @NotBlank(message = "Username can not be null")
    String username;

    @Email(message = "Email format is invalid")
    String email;

    @NotBlank(message = "First name can not be null")
    String firstName;

    @NotBlank(message = "Last name can not be null")
    String lastName;
}
