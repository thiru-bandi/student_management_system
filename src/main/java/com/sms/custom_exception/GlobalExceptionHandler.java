package com.sms.custom_exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(StudentNotFoundException.class)
	public String handleStudentNotFoundException(StudentNotFoundException ex, Model model) {
		model.addAttribute("errorMessage", ex.getMessage());
		return "exception/error_page";
	}

	@ExceptionHandler(CourseNotFoundException.class)
	public String handleCourseNotFoundExcption(CourseNotFoundException ex, Model model) {
		model.addAttribute("errorMessage", ex.getMessage());
		return "exception/error_page";
	}
	
	@ExceptionHandler(StudentPresentInEnrolledObjectException.class)
	public String handleStudnetPresentException(StudentPresentInEnrolledObjectException ex,Model model)
	{
		model.addAttribute("errorMessage", ex.getMessage());
		return "exception/error_page";
	}

	@ExceptionHandler(CoursePresentInEnrolledObjectException.class)
	public String handleCoursePresentException(CoursePresentInEnrolledObjectException ex, Model model) {
		{
			model.addAttribute("errorMessage", ex.getMessage());
			return "exception/error_page";
		}
		
		

	}
}
