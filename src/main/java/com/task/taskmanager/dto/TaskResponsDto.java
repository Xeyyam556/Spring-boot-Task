package com.task.taskmanager.dto;

import com.task.taskmanager.entity.TaskPrority;
import com.task.taskmanager.entity.TaskStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Data
@Getter
@Setter
@AllArgsConstructor
public class TaskResponsDto {
    Integer id;
    String title;
    String description;
    TaskStatus taskStatus=TaskStatus.TODO;
    TaskPrority taskPrority;
    String taksWeight;
    LocalDateTime createAt= LocalDateTime.now();
}
