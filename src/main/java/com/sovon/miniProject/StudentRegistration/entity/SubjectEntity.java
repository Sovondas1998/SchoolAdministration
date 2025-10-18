package com.sovon.miniProject.StudentRegistration.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "Subject")
@Data
@NoArgsConstructor
public class SubjectEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String subjectName;

    @OneToMany(mappedBy = "subject", cascade = CascadeType.ALL)
    @JsonManagedReference //it will mark this class as parent
    //“When serializing a Subject, include Teachers — but when serializing each Teacher, skip its Subject field.”
    private List<TeacherEntity> teachers;

    public SubjectEntity(String subjectName) {
        this.subjectName = subjectName;
    }
}
