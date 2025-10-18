package com.sovon.miniProject.StudentRegistration.service;

import com.sovon.miniProject.StudentRegistration.entity.StudentEntity;
import com.sovon.miniProject.StudentRegistration.entity.TeacherEntity;
import com.sovon.miniProject.StudentRegistration.entity.UserEntity;
import com.sovon.miniProject.StudentRegistration.enums.Role;
import com.sovon.miniProject.StudentRegistration.repository.StudentRepository;
import com.sovon.miniProject.StudentRegistration.repository.TeacherRepository;
import com.sovon.miniProject.StudentRegistration.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private TeacherRepository teacherRepository;
    @Autowired
    private StudentRepository studentRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserEntity registerUser(String username, String rawPassword, Role role) {
        UserEntity user = new UserEntity();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(rawPassword));
        user.setRole(role);

        // ✅ Fetch name automatically based on role
        switch (role) {
            case TEACHING_STAFF, NON_TEACHING_STAFF -> {
                TeacherEntity teacher = teacherRepository.findByEmployeeID(username);
                if (teacher == null) {
                    throw new RuntimeException("Teacher with EmployeeID " + username + " not found");
                }
                user.setName(teacher.getName());
                user.setUsername(teacher.getEmployeeID()); // optional, same as username
            }
            case STUDENT -> {
                StudentEntity student = studentRepository.findByStudentID(username)
                        .orElseThrow(() ->
                                new RuntimeException("Student with ID " + username + " not found"));
                user.setName(student.getName());
                user.setUsername(student.getStudentID()); // optional
            }
        }


        return userRepository.save(user);
    }

    public boolean login(String username, String password) {
        Optional<UserEntity> optionalUser = userRepository.findByUsername(username);
        if (optionalUser.isEmpty()) {
            return false;
        }
        return passwordEncoder.matches(password, optionalUser.get().getPassword());
    }

}
