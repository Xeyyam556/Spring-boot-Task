package com.task.taskmanager.entity.enums;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "users")
@Setter
@Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    Integer id;

    @Column(name = "username", nullable = false, unique = true, length = 30)
    String username;

    @Column(name = "password", nullable = false, length = 254)
    String password;

    @Column(name = "email", nullable = false, unique = true, length = 40)
    String email;

    @Column(name = "first_name", length = 50)
    String firstName;

    @Column(name = "last_name", length = 50)
    String lastName;

    @Column(name = "is_enabled", nullable = false)
    boolean isEnabled = true;
}
