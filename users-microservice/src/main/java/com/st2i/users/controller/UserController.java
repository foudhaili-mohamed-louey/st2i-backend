package com.st2i.users.controller;

import com.st2i.users.dto.UserAuthDTO;
import com.st2i.users.dto.UserCreateDTO;
import com.st2i.users.dto.UserResponseDTO;
import com.st2i.users.dto.UserUpdateDTO;
import com.st2i.users.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Create a new user
    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(@RequestBody UserCreateDTO userDTO) {
        UserResponseDTO createdUser = userService.createUser(userDTO);
        return ResponseEntity.ok(createdUser);
    }

    // Update an existing user
    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> updateUser(@PathVariable("id") Long id,
                                                      @RequestBody UserUpdateDTO userDTO) {
        UserResponseDTO updatedUser = userService.updateUser(id, userDTO);
        return ResponseEntity.ok(updatedUser);
    }

    // Delete a user
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable("id") Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    // Get user by ID
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable("id") Long id) {
        UserResponseDTO user = userService.getUserById(id);
        return ResponseEntity.ok(user);
    }

    // Get all users
    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        List<UserResponseDTO> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    // Get all active users
    @GetMapping("/active")
    public ResponseEntity<List<UserResponseDTO>> getAllActiveUsers() {
        List<UserResponseDTO> activeUsers = userService.getAllActiveUsers();
        return ResponseEntity.ok(activeUsers);
    }

    // Get all inactive users
    @GetMapping("/inactive")
    public ResponseEntity<List<UserResponseDTO>> getNonActiveUsers() {
        List<UserResponseDTO> inactiveUsers = userService.getNonActiveUsers();
        return ResponseEntity.ok(inactiveUsers);
    }

    // User login
    @PostMapping("/login")
    public ResponseEntity<UserResponseDTO> login(@RequestBody UserAuthDTO authDTO) {
        UserResponseDTO user = userService.login(authDTO);
        return ResponseEntity.ok(user);
    }

    // Get users by role code
    @GetMapping("/role/{roleCode}")
    public ResponseEntity<List<UserResponseDTO>> getUsersByRole(@PathVariable("roleCode") String roleCode) {
        List<UserResponseDTO> users = userService.getUsersByRole(roleCode);
        return ResponseEntity.ok(users);
    }
}
