package com.st2i.users.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonPropertyOrder({
        "idUser",
        "firstName",
        "lastName",
        "email",
        "phone",
        "photoUrl",
        "hireDate",
        "isActive",
        "roleCode",
        "createdAt"
})
public class UserResponseDTO { //what frontend receives from backend : no pw


        private Long idUser;
        private String firstName;
        private String lastName;
        private String email;
        private String phone;
        private String photoUrl;
        private LocalDate hireDate;
        private LocalDateTime createdAt;
        private Boolean isActive;

        private String roleCode;


}
