package com.sms.service;

import java.util.List;

import com.sms.entity.Course;

public interface CourseService {

	void addCourse(Course course);
	List<Course> getCourses();
	void deleteCourse(Long id);
	Course getCourse(Long id);
	void updateCourse(Course course,Long id);

}
