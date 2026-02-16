package com.st2i.users.service;

import com.st2i.users.dto.RoleDTO;
import com.st2i.users.entities.Role;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface RoleService {

    RoleDTO createRole(Role role);
    RoleDTO updateRole(Role role);
    void deleteRole(Role role);
    List<RoleDTO> getRoles();
    Optional<Role> findByName(String name);
    Optional<Role> findByCode(String code);

}
