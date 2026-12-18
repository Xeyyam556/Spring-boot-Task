package com.task.taskmanager.controller;

import com.task.taskmanager.dto.request.CreateRoleRequestDto;
import com.task.taskmanager.dto.response.RoleResponseDto;
import com.task.taskmanager.entity.enums.RoleEntity;
import com.task.taskmanager.service.RoleService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import java.util.List;

@RestController
@RequestMapping("api/roles")
public class RoleController {
    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public void save(@RequestBody @Valid CreateRoleRequestDto requestDto) {
        roleService.save(requestDto);
    }


    public List<RoleResponseDto> getAll(){
        return roleService.getAll();
    }
}
