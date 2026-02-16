package com.st2i.users.repository;

import com.st2i.users.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {


    List<User> findByIsActiveTrue();

    List<User> findByIsActiveFalse();

    List<User> findByFirstName(String firstName);

    List<User> findByLastName(String lastName);

    Optional<User> findByEmail(String email);

    List<User> findByRole_Code(String roleCode);


}
