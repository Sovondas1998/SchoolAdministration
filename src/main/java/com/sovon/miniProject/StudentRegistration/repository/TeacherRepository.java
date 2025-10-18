package com.sovon.miniProject.StudentRegistration.repository;

import com.sovon.miniProject.StudentRegistration.entity.TeacherEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepository extends JpaRepository<TeacherEntity,Long> {
    TeacherEntity findByEmployeeID(String employeeID);
}
