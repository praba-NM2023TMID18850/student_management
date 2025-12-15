package com.studentmanagement;

import org.springframework.beans.factory.annotation.Autowired;

import com.studentmanagement.entity.Student;
import com.studentmanagement.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StudentManagementSystemApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(StudentManagementSystemApplication.class, args);
	}

	@Autowired
	private StudentRepository StudentRepository;
	@Override
	public void run(String... args) throws Exception {
//		Student student1= new Student("Ramesh","kasi","rameshkasi@gmail.com");
//		StudentRepository.save(student1);
//		Student Student2=new Student("praba","Ramesh","prabaramesh@gmail.com");
//		StudentRepository.save(Student2);
//		Student Student3=new Student("nivetha","Ramesh","nivetharamesh@gmail.com");
//		StudentRepository.save(Student3);
		
		
	}

}
