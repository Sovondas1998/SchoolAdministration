package com.sovon.miniProject.StudentRegistration.util;

import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class StudentIdGenerator {
    public String generate(String schoolName, String className) {
        int randomNum = new Random().nextInt(900000) + 100000; // 6-digit random
        return schoolName + "_" + className + "_" + randomNum;
    }
}
