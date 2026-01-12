package com.example.CollageAdmission.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="roles")
@Data
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
//Stored in DB as numbers ❌ if not use @Enumerated (enumType.string
    @Enumerated(EnumType.STRING)
    @Column
    private  ERole name;
}

