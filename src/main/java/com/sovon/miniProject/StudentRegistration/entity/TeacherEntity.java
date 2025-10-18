package com.sovon.miniProject.StudentRegistration.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.sovon.miniProject.StudentRegistration.util.Encryption;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Random;

@Entity
@Table(name = "teachers")
@Data
public class TeacherEntity {
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private long id;

    private String name;
    private String designation;

    private String email;
    private String address;
    private String phone;
    private String employeeID;

    @ManyToOne
    @JoinColumn(name = "subject_ID")
    @JsonBackReference //it will prevent looping
    //“When serializing a Subject, include Teachers — but when serializing each Teacher, skip its Subject field.”
    private SubjectEntity subject;

//    @PrePersist
//    @PreUpdate
//    public void prePersistOrUpdate() {
//        // Generate random employeeID if null
//        if (this.employeeID == null) {
//            int randomId = new Random().nextInt(9000) + 1000;
//            this.employeeID = String.valueOf(randomId);
//        }
//
//        // Encrypt sensitive data before saving
//        email = Encryption.encrypt(email);
//        address = Encryption.encrypt(address);
//        phone = Encryption.encrypt(phone);
//    }
//
//    public String getEmail(){
//        return Encryption.decrypt(email);
//    }
//
//    public String getPhone(){
//        return Encryption.decrypt(phone);
//    }
//
//    public String getAddress(){
//        return Encryption.decrypt(address);
//    }


}
