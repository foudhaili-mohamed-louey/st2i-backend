package com.st2i.users.service;

import com.st2i.users.dto.RoleDTO;
import com.st2i.users.entities.Role;
import com.st2i.users.mapper.RoleMapper;
import com.st2i.users.repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class RoleServiceImp implements RoleService {

    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;


    public RoleServiceImp(RoleRepository roleRepository, RoleMapper roleMapper) {
        this.roleRepository = roleRepository;
        this.roleMapper = roleMapper;
    }

    @Override
    public RoleDTO createRole(Role role) {
        Role savedRole = roleRepository.save(role);
        return roleMapper.toDTO(savedRole);
    }

    @Override
    public RoleDTO updateRole(Role role) {
        Role existingRole = roleRepository.findById(role.getIdRole()).orElseThrow(() -> new RuntimeException("Role not found"));

        existingRole.setName(role.getName());
        existingRole.setCode(role.getCode());

        Role updatedRole = roleRepository.save(existingRole);
        return roleMapper.toDTO(updatedRole);
    }

    @Override
    public void deleteRole(Role role) {
        Role existingRole = roleRepository.findById(role.getIdRole()).orElseThrow(() -> new RuntimeException("Role not found"));
        roleRepository.delete(existingRole);
    }

    @Override
    public List<RoleDTO> getRoles() {
        List<RoleDTO> result = new ArrayList<>();
        List<Role> roles = roleRepository.findAll();
        for (Role role : roles) {
            result.add(roleMapper.toDTO(role));
        }
        return result;
    }

    @Override
    public Optional<Role> findByName(String name) {
        return roleRepository.findByName(name);
    }

    @Override
    public Optional<Role> findByCode(String code) {
        return roleRepository.findByCode(code);
    }
}
