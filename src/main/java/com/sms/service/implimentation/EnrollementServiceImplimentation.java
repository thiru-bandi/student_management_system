package com.sms.service.implimentation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.sms.entity.Course;
import com.sms.entity.Enrollement;
import com.sms.entity.Student;
import com.sms.repository.EnrollementRepository;
import com.sms.service.EnrollementService;
@Component
public class EnrollementServiceImplimentation implements EnrollementService{

	@Autowired
	private EnrollementRepository enrollementRepository;
	
	
	@Override
	public void saveEnrollement(Enrollement enrollement) {
		// TODO Auto-generated method stub
		enrollementRepository.save(enrollement);
	}
	
	@Override
	public List<Enrollement> showByStudent(Student student) {
		
		return enrollementRepository.findByStudent(student);
	}
	
	@Override
	public List<Enrollement> showByCouse(Course course) {
		// TODO Auto-generated method stub
		return enrollementRepository.findByCourse(course);
	}
	
	
	
	@Override
	public boolean isExistEnrollment(Student student, Course course) {
		// TODO Auto-generated method stub
		return enrollementRepository.existsByStudentAndCourse(student, course);
	}
	
	@Override
	public Enrollement getEnrollement(Student student, Course course) {
		// TODO Auto-generated method stub
		return enrollementRepository.findByStudentAndCourse(student, course);
	}
	@Override
	public void deleteEnrollement(Enrollement en) {
		// TODO Auto-generated method stub
		enrollementRepository.delete(en);
	}
}
