package com.task.taskmanager.service;

import com.task.taskmanager.dto.request.ChangeTaskRequsetDto;
import com.task.taskmanager.dto.request.ChangeTaskStatusRequestDto;
import com.task.taskmanager.dto.response.PageResponseDto;
import com.task.taskmanager.dto.request.AddTaskRequestDto;
import com.task.taskmanager.dto.response.AllTasksResponseDto;
import com.task.taskmanager.dto.response.TaskResponsDto;
import com.task.taskmanager.dto.request.UpdateTaskRequestDto;
import com.task.taskmanager.entity.enums.TaskEntity;
import com.task.taskmanager.entity.enums.TaskPrority;
import com.task.taskmanager.entity.enums.TaskStatus;
import com.task.taskmanager.entity.enums.UserEntity;
import com.task.taskmanager.exception.*;
import com.task.taskmanager.mapper.TaskMapper;
import com.task.taskmanager.repository.TaskRepository;
import com.task.taskmanager.repository.UserRepository;
import com.task.taskmanager.specification.TaskSpesification;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.expression.spel.ast.Assign;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
public class TaskService {

    private final TaskRepository repository;


    private final TaskMapper mapper;
    private final UserService userService;

    public TaskService(TaskRepository repository, UserService userService, TaskMapper mapper) {
        this.repository = repository;
        this.mapper=mapper;
        this.userService = userService;
    }


    @Transactional(readOnly = true)
    public PageResponseDto<AllTasksResponseDto> getAll(
            int pageNumber,
            int pageSize,
            TaskStatus taskStatus,
            TaskPrority taskPrority
    ) {

        Pageable pageable = PageRequest.of(
                pageNumber,
                pageSize,
                Sort.by(Sort.Direction.DESC,"id")

        );
        Specification<TaskEntity> specification=Specification.allOf(
                TaskSpesification.isActive(),
                TaskSpesification.hasTaskStatus(taskStatus),
                TaskSpesification.hasTaskPriority(taskPrority)
        );

        Page<TaskEntity> page = repository.findAll(specification, pageable);
        List<AllTasksResponseDto> elements = page.getContent()
                .stream()
                .map(mapper::toAllTasksResponseDtoFromEntity)
                .toList();

        return new PageResponseDto<>(
                elements,
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.hasNext()
        );
    }
    @Transactional (readOnly = true)
    public TaskResponsDto getById(Integer id) {
        TaskEntity taskEntity=getEntityById(id);
        return mapper.toTaskResponseDtoFromEntity(taskEntity);

    }

    public void changeAssignee(Integer id, Integer newAssigneeId) {
        TaskEntity taskEntity = getEntityById(id);

        if(taskEntity.getAssignee().getId().equals(newAssigneeId)) {
            throw new InvalidTaskAssignmentException("Invalid task assignment");
        }

        if(taskEntity.getTaskStatus().equals(TaskStatus.DONE) || !taskEntity.getStatus()) {
            throw new InvalidTaskModificationException("Invalid task modification");
        }

        UserEntity userEntity = userService.getUserEntityById(newAssigneeId);
        taskEntity.setAssignee(userEntity);

        repository.save(taskEntity);
    }

    public void changeTaskStatus(Integer id, ChangeTaskStatusRequestDto requestDto) {
        TaskEntity taskEntity = getEntityById(id);

        if(taskEntity.getTaskStatus().equals(TaskStatus.DONE) || !taskEntity.getStatus()) {
            throw new InvalidTaskModificationException("Invalid task modification");
        }

        taskEntity.setTaskStatus(requestDto.getTaskStatus());
        repository.save(taskEntity);
    }

    public void changeTaskStatus(Integer id, ChangeTaskRequsetDto requestDto){
        TaskEntity taskEntity=getEntityById(id);

        if (taskEntity.getStatus().equals(TaskStatus.DONE)|| !taskEntity.getStatus()){
            throw new InvalidTaskModificationException("Invalid task modification");
        }

        taskEntity.setTaskStatus(requestDto.getTaskStatus());

        repository.save(taskEntity);
    }

    public void saveTask(AddTaskRequestDto requestDto){
        log.debug("Task saving, title={}", requestDto.getTitle());
        UserEntity createdBy=userService.getUserEntityById(requestDto.getCreatedBy());
        UserEntity Assignee = userService.getUserEntityById(requestDto.getAssigneeId());
        if (repository.existsByTitleIgnoreCase(requestDto.getTitle())) {
            log.warn("Task already exists, title={}", requestDto.getTitle());
            throw new TaskAlreadyExistsException("Task already exists");
        }
        TaskEntity converterEntity = mapper.toEntityFromAddTaskRequestDto(requestDto);
        converterEntity.setCreatedBy(createdBy);
        converterEntity.setAssignee(Assignee);
        TaskEntity entity=repository.save(converterEntity);
        log.info("Task created, id={}",entity.getId());
    }
    public void deleteById (Integer id){
        log.debug("Task deleting, id={}",id);
        TaskEntity entity = getEntityById(id);

        if (entity.getStatus().equals(false)) {
            log.warn("Task already deleted, id={}",id);
            throw new TaskAlreadyDeletedException("Task already deleted");
        }

        entity.setStatus(false);
        repository.save(entity);
        log.info("Task deleted, id={}",id);
    }
    public void updateTask(Integer id, UpdateTaskRequestDto requestDto){
        log.debug("Task updating, id={}", id);
        TaskEntity entity = getEntityById(id);

        if (repository.existsByTitleIgnoreCaseAndIdNot(requestDto.getTitle(), id)) {
            log.warn("Task already exists, id={}, title={}", id, requestDto.getTitle());
            throw new TaskAlreadyExistsException("Task already exists");
        }

        if(!entity.getStatus() || entity.getTaskStatus().equals(TaskStatus.DONE)) {            log.warn("Task modification failed, id={}, status={}, taskStatus={}",
                    id, entity.getStatus(), entity.getTaskStatus());
            throw new InvalidTaskModificationException("Invalid task modification");
        }

        entity.setTitle(requestDto.getTitle());
        entity.setDescription(requestDto.getDescription());
        entity.setTaskPrority(requestDto.getTaskPrority());
        entity.setTaksWeight(requestDto.getTaksWeight());
        repository.save(entity);
        log.info("Task updated, id={}",id);

    }
    private TaskEntity getEntityById(Integer id){
        return repository.findByIdAndStatusTrue(id)
                .orElseThrow(() -> {
                    log.warn("Task not found, id={}", id);
                    return new TaskNotFoundException("Task not found");
                });
    }


}