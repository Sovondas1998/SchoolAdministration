package com.sovon.miniProject.StudentRegistration.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "students")
@Data
public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // DB auto-increment PK
    private Long id;

    @Column(name = "student_id", nullable = false, unique = true)
    private String studentID;  // Unique Student ID generated in service

    private String name;
    private String schoolName;
    private String className;
    private int age;
    private String email;
    private String phoneNumber;
    private LocalDate registrationDate;
    private String fullAddress;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "street", column = @Column(name = "street")),
            @AttributeOverride(name = "city", column = @Column(name = "city")),
            @AttributeOverride(name = "state", column = @Column(name = "state")),
            @AttributeOverride(name = "zipCode", column = @Column(name = "zip_code"))
    })
    private Address address;
}
