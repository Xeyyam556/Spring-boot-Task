package com.task.taskmanager.service;

import com.task.taskmanager.dto.request.CreateRoleRequestDto;
import com.task.taskmanager.dto.response.RoleResponseDto;
import com.task.taskmanager.entity.enums.RoleEntity;
import com.task.taskmanager.exception.RoleNotFoundException;
import com.task.taskmanager.repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

  public void  save(CreateRoleRequestDto requestDto){
      RoleEntity entity=new RoleEntity();
      entity.setAuthority(requestDto.getRoleName());

      roleRepository.save(entity);
  }
  public List<RoleResponseDto> getAll(){
        return roleRepository.findAll().stream()
                .map(entity -> new RoleResponseDto(entity.getId(), entity.getAuthority()))
                .toList();
  }
    protected RoleEntity getRoleEntityById(Integer id) {
        return roleRepository.findById(id)
                .orElseThrow(() -> new RoleNotFoundException("Role not found"));
    }


}
