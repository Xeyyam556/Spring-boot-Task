package com.task.taskmanager.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Data
@FieldDefaults(level=AccessLevel.PRIVATE)
public class TaskEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;

    @Column(name="title",length=30)
    String title;

    @Column(name="description", columnDefinition = "TEXT")
    String description;

    @Column(name="task_status")
    @Enumerated(EnumType.STRING)
    TaskStatus taskStatus=TaskStatus.TODO;

    @Column(name="task_priority")
    @Enumerated(EnumType.STRING)
    TaskPrority taskPrority;

    @Column(name="task_weight")
    String taksWeight;

    @Column(name="status")
    Boolean status=true;

    @Column(name="created_at")
    LocalDateTime createAt= LocalDateTime.now();

  /*  public Object getTaskWeight() {
    }*/
}
