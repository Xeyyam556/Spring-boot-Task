package com.task.taskmanager.dto.response;

import com.task.taskmanager.entity.enums.TaskPrority;
import com.task.taskmanager.entity.enums.TaskStatus;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
@Data
@Getter
@Setter
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TaskResponsDto {
    Integer id;
    String title;
    String description;
    TaskStatus taskStatus=TaskStatus.TODO;
    TaskPrority taskPrority;
    Short taksWeight;
    LocalDateTime createAt;
    UserResponseDto createdBy;
    UserResponseDto assignee;
}
