package com.task.taskmanager.dto.request;

import com.task.taskmanager.entity.enums.TaskPrority;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
@AllArgsConstructor

public class AddTaskRequestDto {
    @NotBlank(message = "Title can not be null")
    String title;
    @NotEmpty(message = "Description can nor be empty")
    String description;
    @NotNull(message = "Priority can not  be null")
    TaskPrority taskPrority;
    @Min(value = 1, message = "Weight must be least 1")
    @Max(value = 10, message = "Weight must be most 10")
    Short taksWeight;
    @NotNull(message = "Created by can not be null")
    Integer createdBy;
    @NotNull(message = "Assigne id can not be null")
    Integer assigneeId;

}
