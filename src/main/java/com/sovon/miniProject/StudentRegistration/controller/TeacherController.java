package com.sovon.miniProject.StudentRegistration.controller;

import com.sovon.miniProject.StudentRegistration.entity.TeacherEntity;
import com.sovon.miniProject.StudentRegistration.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teacher")
public class TeacherController {
    @Autowired
    private TeacherService teacherService;

    @PostMapping("/register")
    public TeacherEntity addteacher(@RequestBody TeacherEntity teacher){
        return teacherService.saveTeacher(teacher);
    }


    @GetMapping("/get")
    public ResponseEntity<List<TeacherEntity>> getAll(){
        return ResponseEntity.ok(teacherService.getAll());
    }
}
