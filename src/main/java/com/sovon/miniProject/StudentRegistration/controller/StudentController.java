package com.sovon.miniProject.StudentRegistration.controller;

import com.sovon.miniProject.StudentRegistration.dto.StudentDTO;
import com.sovon.miniProject.StudentRegistration.entity.StudentEntity;
import com.sovon.miniProject.StudentRegistration.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Register new student
    @PostMapping("/register")
    public ResponseEntity<StudentEntity> register(@RequestBody StudentDTO dto) {
        return ResponseEntity.ok(studentService.register(dto));
    }

    // Get student by studentID
    @GetMapping("/{studentID}")
    public ResponseEntity<StudentEntity> getByID(@PathVariable String studentID) {
        return ResponseEntity.ok(studentService.getByID(studentID));
    }

    // Get all students
    @GetMapping
    public ResponseEntity<List<StudentEntity>> getAll() {
        return ResponseEntity.ok(studentService.getAll());
    }

    // Update student
    @PutMapping("/{studentID}")
    public ResponseEntity<StudentEntity> update(@PathVariable String studentID, @RequestBody StudentDTO dto) {
        return ResponseEntity.ok(studentService.update(studentID, dto));
    }
}
