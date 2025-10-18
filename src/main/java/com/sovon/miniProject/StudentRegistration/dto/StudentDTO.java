package com.sovon.miniProject.StudentRegistration.dto;

import com.sovon.miniProject.StudentRegistration.entity.Address;
import lombok.Data;

@Data
public class StudentDTO {
    private String firstName;
    private String lastName;
    private int age;
    private String email;
    private String phone;
    private String schoolName;
    private String className;
    private Address address;
}
