package com.sovon.miniProject.StudentRegistration.service;

import com.sovon.miniProject.StudentRegistration.entity.TeacherEntity;
import com.sovon.miniProject.StudentRegistration.repository.TeacherRepository;
import com.sovon.miniProject.StudentRegistration.util.Encryption;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class TeacherService {

    @Autowired
    private TeacherRepository teacherRepository;

    private final Random random = new Random();

    public TeacherEntity saveTeacher(TeacherEntity teacher){
        teacher.setEmployeeID(String.valueOf(1000 + random.nextInt(9000))); // random 4-digit

        // Encrypt sensitive fields
        teacher.setEmail(Encryption.encrypt(teacher.getEmail()));
        teacher.setPhone(Encryption.encrypt(teacher.getPhone()));
        teacher.setAddress(Encryption.encrypt(teacher.getAddress()));

        return teacherRepository.save(teacher);

    }


    public List<TeacherEntity> getAll() {
        List<TeacherEntity> teachers = teacherRepository.findAll();

        //Decrypt before sending
        teachers.forEach(t->{
            t.setEmail(Encryption.decrypt(t.getEmail()));
            t.setPhone(Encryption.decrypt(t.getPhone()));
            t.setAddress(Encryption.decrypt(t.getAddress()));
        });

        return teachers;

    }
}
