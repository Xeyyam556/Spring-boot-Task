package com.task.taskmanager.controller;

import com.task.taskmanager.dto.request.ChangeTaskRequsetDto;
import com.task.taskmanager.dto.response.AllTasksResponseDto;
import com.task.taskmanager.dto.response.PageResponseDto;
import com.task.taskmanager.dto.response.TaskResponsDto;
import com.task.taskmanager.dto.request.AddTaskRequestDto;
import com.task.taskmanager.dto.request.UpdateTaskRequestDto;
import com.task.taskmanager.entity.enums.TaskPrority;
import com.task.taskmanager.entity.enums.TaskStatus;
import com.task.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskController   {
    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }
    @GetMapping
    public PageResponseDto<AllTasksResponseDto> getAll(

            @RequestParam(defaultValue = "0") int pageNumber,
           @RequestParam (defaultValue = "10") int pageSize,
            @RequestParam(required = false) TaskStatus taskStatus,
            @RequestParam(required = false) TaskPrority taskPrority
    ) {
        return  service.getAll(pageNumber,pageSize, taskStatus, taskPrority);
    }
    @GetMapping("{id}")
    public TaskResponsDto getById(@PathVariable Integer id) {
        return service.getById(id);

    }

    @PostMapping
    public void saveTask(@RequestBody @Valid AddTaskRequestDto requestDto){
         service.saveTask(requestDto);
    }

    @PatchMapping("/assignee/{id/{assignee}")
    public void changeAssignee(
            @PathVariable Integer id,
            @PathVariable Integer assigneeId)
    {
        service.changeAssignee(id,assigneeId );
    }

    @PatchMapping("/status/id")
    public void changeStatus(
            @PathVariable Integer id,
          @RequestBody @Valid ChangeTaskRequsetDto requestDto){
        service.changeTaskStatus(id,requestDto);
    }

        @DeleteMapping("{id} ")
    public void deleteById (@PathVariable Integer id){
         service.  deleteById(id);
    }
    @PutMapping("/{id}")
    public void updateTask(@PathVariable Integer id,
                           @RequestBody  @Valid UpdateTaskRequestDto requestDto){

     service.updateTask(id, requestDto);

    }

}
