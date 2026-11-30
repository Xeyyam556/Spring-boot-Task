package com.task.taskmanager.dto.request;

import com.task.taskmanager.entity.enums.TaskStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)

public class ChangeTaskRequsetDto {
    @NotNull(message = "Task status con not be null")
    TaskStatus taskStatus;
}
