package com.task.taskmanager.specification;

import com.task.taskmanager.entity.enums.TaskEntity;
import com.task.taskmanager.entity.enums.TaskPrority;
import com.task.taskmanager.entity.enums.TaskStatus;
import org.springframework.data.jpa.domain.Specification;

public class TaskSpesification {
    private TaskSpesification() {
    }
    public static Specification<TaskEntity>isActive( ){
        return (root, query, criteriaBuilder) -> {
          return criteriaBuilder.isTrue(root.get("status"));
        };
    }
    public static Specification<TaskEntity>hasTaskStatus(TaskStatus taskStatus){
        return (root, query, criteriaBuilder) -> {
            if (taskStatus==null)return null;
            return criteriaBuilder.equal(root.get("taskStatus"),taskStatus);
        };
    }
    public static Specification<TaskEntity>hasTaskPriority(TaskPrority taskPrority){
        return (root, query, criteriaBuilder) -> {
            if (taskPrority==null)return null;
            return criteriaBuilder.equal(root.get("taskPriority"),taskPrority);
        };
    }
}
