package com.example.CollageAdmission.repository;

import org.apache.catalina.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    //" Optional" use when The result may or may not exist
    //Prevents NullPointerException
    //Forces you to handle the "user not found" case
    Optional<User>findByUsername(String username);

    Boolean existsUserByUsername(String username);

    Boolean existsByEmail(String email);

}
