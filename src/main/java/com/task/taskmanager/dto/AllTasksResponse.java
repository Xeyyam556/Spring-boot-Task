package com.task.taskmanager.dto;


import com.task.taskmanager.entity.TaskStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Data
@Getter
@Setter
@AllArgsConstructor
public class AllTasksResponse {
    Integer id;
    String title;
    TaskStatus taskStatus ;

    }
