package com.st2i.users.service;

import com.st2i.users.dto.UserAuthDTO;
import com.st2i.users.dto.UserCreateDTO;
import com.st2i.users.dto.UserResponseDTO;
import com.st2i.users.dto.UserUpdateDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {



    UserResponseDTO createUser(UserCreateDTO user);


    UserResponseDTO updateUser(Long idUser, UserUpdateDTO user);


    void deleteUser(Long idUser);


    UserResponseDTO getUserById(Long idUser);


    List<UserResponseDTO> getAllUsers();


    List<UserResponseDTO> getAllActiveUsers();


    List<UserResponseDTO> getNonActiveUsers();

    List<UserResponseDTO> getUsersByRole(String roleCode);

    UserResponseDTO login(UserAuthDTO userAuthDTO);

}
