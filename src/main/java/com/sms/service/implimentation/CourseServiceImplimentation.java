package com.sms.service.implimentation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.sms.custom_exception.CourseNotFoundException;
import com.sms.custom_exception.CoursePresentInEnrolledObjectException;
import com.sms.entity.Course;
import com.sms.entity.Enrollement;
import com.sms.repository.CourseRepository;
import com.sms.service.CourseService;
import com.sms.service.EnrollementService;

@Component
public class CourseServiceImplimentation implements CourseService{

	@Autowired
	private EnrollementService enrollementService;
	
	@Autowired
	private CourseRepository courseRepository;
	
	
	@Override
	public void addCourse(Course course) {
		// TODO Auto-generated method stub
		courseRepository.save(course);
	}
	
	@Override
	public List<Course> getCourses() {
		
		return courseRepository.findAll();
	}
	
	@Override
	public void deleteCourse(Long id) {
		// TODO Auto-generated method stub
	    Course course=	courseRepository.findById(id).
		orElseThrow(()->new CourseNotFoundException("course not found "));
	    
	    List<Enrollement> list=enrollementService.showByCouse(course);
	    if(list.isEmpty())
		courseRepository.deleteById(id);
	    else
	    	throw new CoursePresentInEnrolledObjectException("these course is taking by some one so we can't remove");
	}
	
	@Override
	public Course getCourse(Long id) {
		// TODO Auto-generated method stub
		return courseRepository.findById(id).
				orElseThrow(()->new CourseNotFoundException("course not found "));
	}
	
	@Override
	public void updateCourse(Course course,Long id) {
		// TODO Auto-generated method stub
		
		Course old=getCourse(id);
		old.setCost(course.getCost());
		old.setCourseName(course.getCourseName());
		old.setDescription(course.getDescription());
		old.setDuration(course.getDuration());
		courseRepository.save(old);
	}
}
