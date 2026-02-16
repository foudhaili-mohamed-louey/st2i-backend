package com.st2i.users.mapper;

import com.st2i.users.dto.RoleDTO;
import com.st2i.users.entities.Role;
import org.springframework.stereotype.Component;

@Component
public class RoleMapper {

    public RoleDTO toDTO(Role role) {
        return new RoleDTO(role.getName(), role.getCode());
    }

    public Role toEntity(RoleDTO dto) {
        Role role = new Role();
        role.setName(dto.getName());
        role.setCode(dto.getCode());
        return role;
    }
}
