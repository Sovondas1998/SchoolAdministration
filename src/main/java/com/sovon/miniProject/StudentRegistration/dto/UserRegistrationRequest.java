package com.sovon.miniProject.StudentRegistration.dto;

import com.sovon.miniProject.StudentRegistration.enums.Role;
import lombok.Data;

@Data
public class UserRegistrationRequest {

    private String username;
    private String password;
    private String confirmPassword;
    private Role role;

}
