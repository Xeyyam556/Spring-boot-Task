package com.task.taskmanager.mapper;

import com.task.taskmanager.dto.request.AddUserRequestDto;
import com.task.taskmanager.dto.response.AllUserResponseDto;
import com.task.taskmanager.dto.response.UserResponseDto;
import com.task.taskmanager.entity.enums.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserEntity toEntityFromAddUsersRequestDto(AddUserRequestDto requestDto) {
        UserEntity entity = new UserEntity();
        entity.setUsername(requestDto.getUsername().trim().toLowerCase());
        entity.setEmail(requestDto.getEmail().trim().toLowerCase());
        entity.setFirstName(null);
        entity.setLastName(null);

        return entity;
    }

    public UserResponseDto toUserResponseDtoFromEntity(UserEntity entity) {
        return new UserResponseDto(
                entity.getId(),
                entity.getUsername(),
                entity.getPassword(),
                entity.getEmail(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.isEnabled()
        );
    }
    public AllUserResponseDto toAllUserResponseDtoFromEntity(UserEntity entity) {
        return new AllUserResponseDto(
                entity.getId(),
                entity.getUsername(),
                entity.getEmail()
        );
    }

}
