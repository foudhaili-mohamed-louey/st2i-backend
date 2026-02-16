package com.st2i.users.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserUpdateDTO {  //update profile no ID no createdAt

    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String phone;
    private String photoUrl;
    private LocalDate hireDate;
    private Boolean isActive;

    private String roleCode;
}
