package com.example.CollageAdmission.repository;

import com.example.CollageAdmission.entity.ERole;
import com.example.CollageAdmission.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role,Integer> {
    Optional<Role> findByName(ERole name);
}
