package com.task.taskmanager.service;

import com.task.taskmanager.entity.TaskEntity;
import com.task.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<TaskEntity> getAll() {
        return repository.findAll();
    }

    public TaskEntity getById(Integer id) {
        return repository.findById(id).get();
    }

    public void saveTask(TaskEntity taskEntity) {
        repository.save(taskEntity);
    }
}