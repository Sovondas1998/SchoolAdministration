package com.sovon.miniProject.StudentRegistration;

import com.sovon.miniProject.StudentRegistration.entity.SubjectEntity;
import com.sovon.miniProject.StudentRegistration.repository.SubjectRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class StudentRegistrationApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudentRegistrationApplication.class, args);
	}

	@Bean
	CommandLineRunner run(SubjectRepository subjectRepository) {
		return args -> {
			subjectRepository.save(new SubjectEntity("Mathematics"));
			subjectRepository.save(new SubjectEntity("Physics"));
			subjectRepository.save(new SubjectEntity("Chemistry"));
		};
	}

}
