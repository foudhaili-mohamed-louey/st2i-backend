package com.st2i.users.service;

import com.st2i.users.dto.UserAuthDTO;
import com.st2i.users.dto.UserCreateDTO;
import com.st2i.users.dto.UserResponseDTO;
import com.st2i.users.dto.UserUpdateDTO;
import com.st2i.users.entities.User;
import com.st2i.users.mapper.UserMapper;
import com.st2i.users.repository.UserRepository;
import com.st2i.users.security.PasswordEncoderService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImp implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoderService passwordEncoderService;

    public UserServiceImp(UserRepository userRepository, UserMapper userMapper, PasswordEncoderService passwordEncoderService) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.passwordEncoderService = passwordEncoderService;
    }

    @Override
    public UserResponseDTO createUser(UserCreateDTO userDTO) {
        User user = userMapper.toEntity(userDTO);
        user.setPassword(passwordEncoderService.encode(user.getPassword()));
        User savedUser = userRepository.save(user);
        return userMapper.toResponseDTO(savedUser);
    }

    @Override
    public UserResponseDTO updateUser(Long idUser, UserUpdateDTO userDTO) {
        User existingUser = userRepository.findById(idUser).orElseThrow(() -> new RuntimeException("User not found"));

        userMapper.updateDTOtoEntity(userDTO, existingUser);
        existingUser.setPassword(passwordEncoderService.encode(existingUser.getPassword()));

        User savedUser = userRepository.save(existingUser);
        return userMapper.toResponseDTO(savedUser);
    }

    @Override
    public void deleteUser(Long idUser) {
        User existingUser = userRepository.findById(idUser).orElseThrow(() -> new RuntimeException("User not found"));
        userRepository.delete(existingUser);
    }

    @Override
    public UserResponseDTO getUserById(Long idUser) {
        User existingUser = userRepository.findById(idUser).orElseThrow(() -> new RuntimeException("User not found"));
        return userMapper.toResponseDTO(existingUser);
    }

    @Override
    public List<UserResponseDTO> getAllUsers() {
        List<UserResponseDTO> result = new ArrayList<>();
        List<User> users = userRepository.findAll();
        for (User user : users) {
            result.add(userMapper.toResponseDTO(user));
        }
        return result;
    }

    @Override
    public List<UserResponseDTO> getAllActiveUsers() {
        List<UserResponseDTO> result = new ArrayList<>();
        List<User> users = userRepository.findByIsActiveTrue();
        for (User user : users) {
            result.add(userMapper.toResponseDTO(user));
        }
        return result;
    }

    @Override
    public List<UserResponseDTO> getNonActiveUsers() {
        List<UserResponseDTO> result = new ArrayList<>();
        List<User> users = userRepository.findByIsActiveFalse();
        for (User user : users) {
            result.add(userMapper.toResponseDTO(user));
        }
        return result;
    }

    @Override
    public List<UserResponseDTO> getUsersByRole(String roleCode) {
        List<User> users = userRepository.findByRole_Code(roleCode);
        List<UserResponseDTO> result = new ArrayList<>();
        for (User user : users) {
            result.add(userMapper.toResponseDTO(user));
        }
        return result;
    }

    @Override
    public UserResponseDTO login(UserAuthDTO userAuthDTO) {
        User user = userRepository.findByEmail(userAuthDTO.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!passwordEncoderService.matches(userAuthDTO.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        return userMapper.toResponseDTO(user);
    }
}
