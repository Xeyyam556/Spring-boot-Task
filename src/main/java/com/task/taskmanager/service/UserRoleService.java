package com.task.taskmanager.service;


import com.task.taskmanager.dto.request.AssignRoleRequestDto;
import com.task.taskmanager.dto.request.ChangeRoleRequestDto;
import com.task.taskmanager.entity.enums.RoleEntity;
import com.task.taskmanager.entity.enums.UserEntity;
import com.task.taskmanager.entity.enums.UserRoleEntity;
import com.task.taskmanager.exception.UserAlreadyExistsExcaption;
import com.task.taskmanager.exception.UserRoleAlreadyExistsException;
import com.task.taskmanager.exception.UserRoleNotFoundExcaption;
import com.task.taskmanager.repository.UserRoleRepository;
import org.springframework.stereotype.Service;

@Service
public class UserRoleService {

    private final UserRoleRepository repository;
    private final UserService userService;
    private final RoleService roleService;

    public UserRoleService(UserRoleRepository repository, UserService userService, RoleService roleService) {
        this.repository = repository;
        this.userService = userService;
        this.roleService = roleService;
    }

    public void addRole(AssignRoleRequestDto requestDto) {
        RoleEntity roleEntity = roleService.getRoleEntityById(requestDto.getRoleId());
        UserEntity userEntity = userService.getUserEntityById(requestDto.getUserId());

        if (repository.existsByUser_IdAndRole_Id(userEntity.getId(), roleEntity.getId())) {
            throw new UserRoleAlreadyExistsException("User already has this role");
        }

        UserRoleEntity entity = new UserRoleEntity();
        entity.setUser(userEntity);
        entity.setRole(roleEntity);
        repository.save(entity);
    }
    public void changeRole(Integer id, ChangeRoleRequestDto requestDto) {
        UserRoleEntity entity = repository.findById(id)
                .orElseThrow(() -> new UserRoleNotFoundExcaption("User role not found"));

        RoleEntity roleEntity = roleService.getRoleEntityById(requestDto.getRoleId());
        UserEntity userEntity = userService.getUserEntityById(requestDto.getUserId());

        entity.setRole(roleEntity);
        entity.setUser(userEntity);

        repository.save(entity);
    }

    public void deleteRole(Integer id) {
        repository.deleteById(id);
    }
}
