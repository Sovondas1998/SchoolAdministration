package com.sovon.miniProject.StudentRegistration.service;

import com.sovon.miniProject.StudentRegistration.dto.StudentDTO;
import com.sovon.miniProject.StudentRegistration.entity.StudentEntity;
import com.sovon.miniProject.StudentRegistration.repository.StudentRepository;
import com.sovon.miniProject.StudentRegistration.util.StudentIdGenerator;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final StudentIdGenerator studentIdGenerator;

    public StudentService(StudentRepository studentRepository, StudentIdGenerator studentIdGenerator) {
        this.studentRepository = studentRepository;
        this.studentIdGenerator = studentIdGenerator;
    }

    // ✅ Register a new student
    public StudentEntity register(StudentDTO dto) {
        StudentEntity student = new StudentEntity();

        student.setName(dto.getFirstName() + " " + dto.getLastName());
        student.setAge(dto.getAge());
        student.setEmail(dto.getEmail());
        student.setPhoneNumber(dto.getPhone());
        student.setSchoolName(dto.getSchoolName());
        student.setClassName(dto.getClassName());
        student.setAddress(dto.getAddress());
        student.setFullAddress(
                dto.getAddress().getStreet() + ", " +
                        dto.getAddress().getCity() + ", " +
                        dto.getAddress().getState() + " - " +
                        dto.getAddress().getZipCode()
        );

        student.setRegistrationDate(LocalDate.now());

        String generatedId = studentIdGenerator.generate(student.getSchoolName(), student.getClassName());
        System.out.println("Generated StudentID = " + generatedId);
        if (generatedId == null) {
            throw new RuntimeException("Generated StudentID is null!");
        }
        student.setStudentID(generatedId);

        return studentRepository.save(student);
    }

    // ✅ Get by studentID
    public StudentEntity getByID(String id) {
        return studentRepository.findByStudentID(id)
                .orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));
    }

    // ✅ Get all students
    public List<StudentEntity> getAll() {
        return studentRepository.findAll();
    }

    // ✅ Update student
    public StudentEntity update(String id, StudentDTO dto) {
        StudentEntity existing = studentRepository.findByStudentID(id)
                .orElseThrow(() -> new RuntimeException("Student not found!"));

        existing.setName(dto.getFirstName() + " " + dto.getLastName());
        existing.setAge(dto.getAge());
        existing.setEmail(dto.getEmail());
        existing.setPhoneNumber(dto.getPhone());
        existing.setSchoolName(dto.getSchoolName());
        existing.setClassName(dto.getClassName());
        existing.setAddress(dto.getAddress());
        existing.setFullAddress(
                dto.getAddress().getStreet() + ", " +
                        dto.getAddress().getCity() + ", " +
                        dto.getAddress().getState() + " - " +
                        dto.getAddress().getZipCode()
        );

        // regenerate ID if school/class changes
        String newStudentId = studentIdGenerator.generate(dto.getSchoolName(), dto.getClassName());
        existing.setStudentID(newStudentId);

        return studentRepository.save(existing);
    }
}
