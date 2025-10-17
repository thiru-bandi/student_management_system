package com.sms.service;

import java.util.List;

import com.sms.entity.Student;

public interface StudentService {

	boolean addStudent(Student student);
	boolean isMailExist(String mail);
	List<Student> getStudents();
	void deleteStudent(Long id);
	Student editStudent(Long id);
	void updateStudent(Student student);
	Student getStudentById(Long id);
	}
