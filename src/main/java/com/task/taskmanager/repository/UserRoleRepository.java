package com.task.taskmanager.repository;

import com.task.taskmanager.entity.enums.UserRoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRoleRepository extends JpaRepository<UserRoleEntity, Integer> {
    boolean existsByUser_IdAndRole_Id(Integer id, Integer id1);

}
