package com.task.taskmanager.repository;

import com.task.taskmanager.entity.enums.UserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Integer> {
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    boolean existsByEmailAndIdNot(String email, Integer id);
    Optional<UserEntity> findByIdAndIsEnabledTrue(Integer id);
    Page<UserEntity> findAllByIsEnabledTrue(Pageable pageable);

}
