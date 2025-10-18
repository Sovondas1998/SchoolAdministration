package com.sovon.miniProject.StudentRegistration.repository;

import com.sovon.miniProject.StudentRegistration.entity.SubjectEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository extends JpaRepository<SubjectEntity,Long> {
}
