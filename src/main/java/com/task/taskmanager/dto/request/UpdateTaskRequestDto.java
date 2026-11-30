package com.task.taskmanager.dto.request;

import com.task.taskmanager.entity.enums.TaskPrority;
import com.task.taskmanager.entity.enums.TaskStatus;
import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Getter
@Setter
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)

public class UpdateTaskRequestDto {
    @NotBlank(message = "Title can not be null")
    String title;
    @NotEmpty(message = "Description can not be empty")
    String description;
    
    @NotBlank(message = "Priority can not be null")
    TaskPrority taskPrority;
    @Min(value = 1, message = "Weight must be least 1")
    @Max(value = 10, message = "Weight must be most 10")
    Short taksWeight;
}
