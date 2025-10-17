package com.sms.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.sms.entity.Course;
import com.sms.entity.Enrollement;
import com.sms.entity.Student;
import com.sms.repository.EnrollementRepository;
import com.sms.service.CourseService;
import com.sms.service.EnrollementService;
import com.sms.service.StudentService;

@Controller
public class EnrollmentController {

	@Autowired
	private StudentService studentService;
	
	@Autowired
	private CourseService courseService;
	
	@Autowired
	private EnrollementService enrollementService;
	
	@GetMapping("/enrollement")
	public String getEnrollPage(Model model)
	{
		List<Student> students=studentService.getStudents();
		List<Course> courses=courseService.getCourses();
		
		model.addAttribute("courses", courses);
		model.addAttribute("students", students);
		model.addAttribute("enrollement", new Enrollement());
		return "enrollement";
	}
	
	@PostMapping("/saveEnrollement")
	public String saveEnrollement(@RequestParam("student_id") Long studentId,
			                      @RequestParam("course_id") Long courseId,
			                      @RequestParam("enrollDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate enrollDate)
	{
		Student student=studentService.getStudentById(studentId);
		Course course=courseService.getCourse(courseId);
		
		Enrollement enrollement=new Enrollement();
		enrollement.setCourse(course);
		enrollement.setStudent(student);
		enrollement.setEnrollDate(enrollDate);
		
		 boolean isExist = enrollementService.isExistEnrollment(student, course);
		 if(!isExist)
		   enrollementService.saveEnrollement(enrollement);
		 
		return "student/finishpage";
	}
	
	@GetMapping("/deleteCourse/{student_id}/{course_id}")
	public String deleteEnrollmentCourseInStudent(@PathVariable("student_id") Long student_id,
			                        @PathVariable("course_id") Long course_id)
	{
		Student student = studentService.getStudentById(student_id);
		Course course  = courseService.getCourse(course_id);
		Long id=student.getId();
		Enrollement enrollement = enrollementService.getEnrollement(student, course);
		enrollementService.deleteEnrollement(enrollement);
		
		return "redirect:/showCoursesByStudent/"+id;
	}
	
	
	@GetMapping("/deleteStudent/{student_id}/{course_id}")
	public String deleteEnrollmentStudentInCourse(@PathVariable("student_id") Long student_id,
			                        @PathVariable("course_id") Long course_id)
	{
		Student student = studentService.getStudentById(student_id);
		Course course  = courseService.getCourse(course_id);
		Long id=course.getId();
		Enrollement enrollement = enrollementService.getEnrollement(student, course);
		enrollementService.deleteEnrollement(enrollement);
		
		return "redirect:/showStudentByCourse/"+id;
	}
	
	
	
}
