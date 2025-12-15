package com.studentmanagement.service;

import java.util.List;

import com.studentmanagement.entity.Student;

public interface StudentService  {
	List<Student> getAllStudents();
	
	Student saveStudent(Student Student);
	Student getStudentById(Long id);
	Student editStudent(Student Student);
	void deleteStudentById(Long id);

}
