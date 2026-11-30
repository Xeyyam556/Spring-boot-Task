package com.task.taskmanager.mapper;

import com.task.taskmanager.dto.request.AddTaskRequestDto;
import com.task.taskmanager.dto.response.AllTasksResponseDto;
import com.task.taskmanager.dto.response.TaskResponsDto;
import com.task.taskmanager.entity.enums.TaskEntity;
import com.task.taskmanager.entity.enums.TaskStatus;

import org.springframework.stereotype.Component;

@Component
public class TaskMapper {
    private final  UserMapper userMapper;

    public TaskMapper(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public TaskResponsDto toTaskResponseDtoFromEntity(TaskEntity taskEntity) {
        return new TaskResponsDto(
                taskEntity.getId(),
                taskEntity.getTitle(),
                taskEntity.getDescription(),
                taskEntity.getTaskStatus(),
                taskEntity.getTaskPrority(),
                taskEntity.getTaksWeight(),
                taskEntity.getCreateAt(),
                userMapper.toUserResponseDtoFromEntity(taskEntity.getCreatedBy()),
                userMapper.toUserResponseDtoFromEntity(taskEntity.getAssignee())
        );
    }

    public AllTasksResponseDto toAllTasksResponseDtoFromEntity(TaskEntity taskEntity) {
        return new AllTasksResponseDto(
                taskEntity.getId(),
                taskEntity.getTitle(),
                taskEntity.getTaskStatus(),
                userMapper.toAllUserResponseDtoFromEntity(taskEntity.getCreatedBy()),
                userMapper.toAllUserResponseDtoFromEntity(taskEntity.getAssignee())
        );
    }

    public TaskEntity toEntityFromAddTaskRequestDto(AddTaskRequestDto requestDto) {
        TaskEntity entity = new TaskEntity();
        Short taskWeight = requestDto.getTaksWeight() == null ? 0 : requestDto.getTaksWeight();

        entity.setTitle(requestDto.getTitle().trim());
        entity.setDescription(requestDto.getDescription().trim());
        entity.setTaskStatus(TaskStatus.TODO);
        entity.setTaskPrority(requestDto.getTaskPrority());
        entity.setTaksWeight(taskWeight);
        entity.setStatus(true);

        return entity;
    }
}