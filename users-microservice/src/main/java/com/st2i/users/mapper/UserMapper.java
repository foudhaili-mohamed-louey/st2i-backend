package com.st2i.users.mapper;

import com.st2i.users.dto.UserCreateDTO;
import com.st2i.users.dto.UserResponseDTO;
import com.st2i.users.dto.UserUpdateDTO;
import com.st2i.users.entities.Role;
import com.st2i.users.entities.User;
import com.st2i.users.repository.RoleRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class UserMapper {

    private final RoleRepository roleRepository;

    public UserMapper(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public User toEntity(UserCreateDTO dto) {
        User user = new User();
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setPhone(dto.getPhone());
        user.setPhotoUrl(dto.getPhotoUrl());
        user.setHireDate(dto.getHireDate());
        user.setIsActive(dto.getIsActive() != null ? dto.getIsActive() : true);
        user.setCreatedAt(LocalDateTime.now());

        if (dto.getRoleCode() != null) {
            Role role = roleRepository.findByCode(dto.getRoleCode()).orElseThrow(() -> new RuntimeException("Role not found with code: " + dto.getRoleCode()));
            user.setRole(role);
        }

        return user;
    }

    public UserResponseDTO toResponseDTO(User user) {
        return new UserResponseDTO(
                user.getIdUser(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getPhone(),
                user.getPhotoUrl(),
                user.getHireDate(),
                user.getCreatedAt(),
                user.getIsActive(),
                user.getRole() != null ? user.getRole().getCode() : null
        );
    }

    public User updateDTOtoEntity(UserUpdateDTO dto, User existingUser) {
        existingUser.setFirstName(dto.getFirstName());
        existingUser.setLastName(dto.getLastName());
        existingUser.setEmail(dto.getEmail());
        existingUser.setPassword(dto.getPassword());
        existingUser.setPhone(dto.getPhone());
        existingUser.setPhotoUrl(dto.getPhotoUrl());
        existingUser.setHireDate(dto.getHireDate());
        existingUser.setIsActive(dto.getIsActive());

        if (dto.getRoleCode() != null) {
            Role role = roleRepository.findByCode(dto.getRoleCode()).orElseThrow(() -> new RuntimeException("Role not found with code: " + dto.getRoleCode()));
            existingUser.setRole(role);
        }

        return existingUser;
    }
}
