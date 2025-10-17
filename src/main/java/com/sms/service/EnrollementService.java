package com.sms.service;

import java.util.List;

import com.sms.entity.Course;
import com.sms.entity.Enrollement;
import com.sms.entity.Student;

public interface EnrollementService {

	void saveEnrollement(Enrollement enrollement);
	List<Enrollement> showByStudent(Student student);
	List<Enrollement> showByCouse(Course course);
	
	boolean isExistEnrollment(Student student,Course course);
	Enrollement getEnrollement(Student student,Course course);
	void deleteEnrollement(Enrollement en);
}
