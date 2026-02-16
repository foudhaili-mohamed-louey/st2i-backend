package com.st2i.users.controller;

import com.st2i.users.dto.RoleDTO;
import com.st2i.users.entities.Role;
import com.st2i.users.service.RoleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    // Create a new role
    @PostMapping
    public ResponseEntity<RoleDTO> createRole(@RequestBody RoleDTO roleDTO) {
        Role role = new Role();
        role.setName(roleDTO.getName());
        role.setCode(roleDTO.getCode());
        RoleDTO createdRole = roleService.createRole(role);
        return ResponseEntity.ok(createdRole);
    }

    // Update role
    @PutMapping("/{id}")
    public ResponseEntity<RoleDTO> updateRole(@PathVariable Long id, @RequestBody RoleDTO roleDTO) {
        Role role = new Role();
        role.setIdRole(id);
        role.setName(roleDTO.getName());
        role.setCode(roleDTO.getCode());
        RoleDTO updatedRole = roleService.updateRole(role);
        return ResponseEntity.ok(updatedRole);
    }

    // Delete role
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRole(@PathVariable Long id) {
        Role role = new Role();
        role.setIdRole(id);
        roleService.deleteRole(role);
        return ResponseEntity.noContent().build();
    }

    // Get all roles
    @GetMapping
    public ResponseEntity<List<RoleDTO>> getAllRoles() {
        List<RoleDTO> roles = roleService.getRoles();
        return ResponseEntity.ok(roles);
    }

    // Find role by name
    @GetMapping("/name/{name}")
    public ResponseEntity<RoleDTO> getRoleByName(@PathVariable String name) {
        Role role = roleService.findByName(name).orElse(null);
        if (role == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(new RoleDTO(role.getName(), role.getCode()));
    }

    // Find role by code
    @GetMapping("/code/{code}")
    public ResponseEntity<RoleDTO> getRoleByCode(@PathVariable String code) {
        Role role = roleService.findByCode(code).orElse(null);
        if (role == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(new RoleDTO(role.getName(), role.getCode()));
    }
}
