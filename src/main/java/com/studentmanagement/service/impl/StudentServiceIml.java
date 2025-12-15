package com.studentmanagement.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.studentmanagement.entity.Student;
import com.studentmanagement.repository.StudentRepository;
import com.studentmanagement.service.StudentService;
@Service
public class StudentServiceIml implements StudentService {
	private StudentRepository StudentRepository;
	
	public StudentServiceIml(com.studentmanagement.repository.StudentRepository studentRepository) {
		super();
		this.StudentRepository = studentRepository;
	}

	@Override
	public List<Student> getAllStudents() {
		return StudentRepository.findAll();
	
	}

	@Override
	public Student saveStudent(Student Student) {
		return StudentRepository.save(Student);
	}

	@Override
	public Student editStudent(Student Student) {
		return StudentRepository.save(Student);
	}

	@Override
	public Student getStudentById(Long id) {
		return StudentRepository.findById(id).get();
	}

	@Override
	public void deleteStudentById(Long id) {
		StudentRepository.deleteById(id);
	}

}
