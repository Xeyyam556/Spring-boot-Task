package com.task.taskmanager.entity.enums;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString(exclude = {"createdBy","assignee  "})
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@FieldDefaults(level=AccessLevel.PRIVATE)
public class TaskEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
            @EqualsAndHashCode.Include
    Integer id;

    @Column(name="title",length=30, nullable = false,unique = true)
    String title;

    @Column(name="description", columnDefinition = "TEXT",  length = 2000)
    String description;

    @Column(name="task_status", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    TaskStatus taskStatus;

    @Column(name="task_priority", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    TaskPrority taskPrority;

    @Column(name="task_weight")
    Short taksWeight;

    @Column(name="status", nullable = false)
    Boolean status;

    @Column(name="created_at", nullable = false, updatable = false)
    LocalDateTime createAt;


    @Column(name="update_at")
    LocalDateTime updateAt;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="created_by")
    UserEntity createdBy;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="assignee_id", nullable = true)
    UserEntity assignee;


     @PrePersist
    public void onCreate(){
        if (taskStatus==null){
            taskStatus=TaskStatus.TODO;
        }
        if (status==null){
            status=true;
        }
        createAt=LocalDateTime.now();

    }
    @PreUpdate
    public void onUpdate(){
         updateAt=LocalDateTime.now();
    }
  /*  public Object getTaskWeight() {
    }*/
}
