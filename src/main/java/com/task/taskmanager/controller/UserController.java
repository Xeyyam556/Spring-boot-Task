package com.task.taskmanager.controller;

import com.task.taskmanager.dto.request.AddUserRequestDto;
import com.task.taskmanager.dto.request.ChangePasswordRequestDto;
import com.task.taskmanager.dto.request.UpdateUserRequestDto;
import com.task.taskmanager.dto.response.AllUserResponseDto;
import com.task.taskmanager.dto.response.PageResponseDto;
import com.task.taskmanager.dto.response.UserResponseDto;
import com.task.taskmanager.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @GetMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public PageResponseDto<AllUserResponseDto> getAll(
            @RequestParam(defaultValue = "0")  int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize
    ) {
        return service.getAll(pageNumber, pageSize);
    }
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_USER')")
    public UserResponseDto getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PostMapping ("/register")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public void saveUser(@RequestBody @Valid AddUserRequestDto requestDto) {
        service.saveUser(requestDto);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_USER')")
    public void updateUser(@PathVariable Integer id,
                           @RequestBody @Valid UpdateUserRequestDto requestDto) {
        service.updateUser(id, requestDto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public void deleteUserById(@PathVariable Integer id) {
        service.deleteUserById(id);
    }

    @PatchMapping("/activate/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public void activateUser(@PathVariable Integer id) {
        service.activateUserById(id);
    }

    @PatchMapping("/password/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_USER')")
    public void changePassword(
            @PathVariable Integer id,
            @RequestBody @Valid ChangePasswordRequestDto requestDto)
    {
        service.changePassword(id, requestDto);
    }

}
