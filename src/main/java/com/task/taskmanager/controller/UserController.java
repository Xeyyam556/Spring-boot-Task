package com.task.taskmanager.controller;

import com.task.taskmanager.dto.request.AddUserRequestDto;
import com.task.taskmanager.dto.request.UpdateUserRequestDto;
import com.task.taskmanager.dto.response.AllUserResponseDto;
import com.task.taskmanager.dto.response.PageResponseDto;
import com.task.taskmanager.dto.response.UserResponseDto;
import com.task.taskmanager.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @GetMapping
    public PageResponseDto<AllUserResponseDto> getAll(
            @RequestParam(defaultValue = "0")  int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize
    ) {
        return service.getAll(pageNumber, pageSize);
    }
    @GetMapping("/{id}")
    public UserResponseDto getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PostMapping
    public void saveUser(@RequestBody @Valid AddUserRequestDto requestDto) {
        service.saveUser(requestDto);
    }

    @PutMapping("/{id}")
    public void updateUser(@PathVariable Integer id,
                           @RequestBody @Valid UpdateUserRequestDto requestDto) {
        service.updateUser(id, requestDto);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Integer id) {
        service.deleteUser(id);
    }

    @PatchMapping("/activate/{id}")
    public void activateUser(@PathVariable Integer id) {
        service.activateUserById(id);
    }


    // changePassword (PATCH /password/{id}) sonra əlavə olunacaq
}
