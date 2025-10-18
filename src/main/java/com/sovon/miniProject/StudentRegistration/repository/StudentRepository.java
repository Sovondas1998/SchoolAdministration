package com.sovon.miniProject.StudentRegistration.repository;

import com.sovon.miniProject.StudentRegistration.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<StudentEntity, Long> {
    Optional<StudentEntity> findByStudentID(String studentID);
}
