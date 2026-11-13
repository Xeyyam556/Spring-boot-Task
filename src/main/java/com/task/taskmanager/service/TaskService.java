package com.task.taskmanager.service;

import com.task.taskmanager.dto.AllTasksResponse;
import com.task.taskmanager.dto.TaskResponsDto;
import com.task.taskmanager.entity.TaskEntity;
import com.task.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<AllTasksResponse> getAll() {
        return repository.findAll().stream()
                .map(taskEntity -> {
                    return new AllTasksResponse(
                            taskEntity.getId(),
                            taskEntity.getTitle(),
                            taskEntity.getTaskStatus()
                    );
                })
                .collect(Collectors.toList());
    }

    public TaskResponsDto getById(Integer id) {
        TaskEntity taskEntity= repository.findById(id).get();
        return new TaskResponsDto(
                taskEntity.getId(),
                taskEntity.getTitle(),
                taskEntity.getDescription(),
                taskEntity.getTaskStatus(),
                taskEntity.getTaskPrority(),
                taskEntity.getTaksWeight(),
                taskEntity.getCreateAt()
        );
    }

    public void saveTask(TaskEntity taskEntity) {
        repository.save(taskEntity);
    }
    public void deleteById (Integer id){
        repository.deleteById(id);
    }
    public void updateTask(Integer id){
        TaskEntity taskEntity=repository.findById(id).get();
        taskEntity.setStatus(false);
        repository.save(taskEntity);
    }
}