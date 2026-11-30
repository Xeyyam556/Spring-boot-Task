package com.task.taskmanager.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import org.springframework.web.service.annotation.GetExchange;

@Getter
@Setter
@AllArgsConstructor
public class AddUserRequestDto {

    @NotBlank(message = "Username can not be null")
    private String username;

    @NotBlank(message = "Password can not be null")
    private String password;

    @Email(message = "Email format is invalid")
    private String email;
}
