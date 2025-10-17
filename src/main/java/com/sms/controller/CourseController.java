package com.sms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.sms.entity.Course;
import com.sms.entity.Enrollement;
import com.sms.service.CourseService;
import com.sms.service.EnrollementService;

import jakarta.validation.Valid;

@Controller
public class CourseController {

	@Autowired
	private CourseService courseService;
	
	@Autowired
	private EnrollementService enrollementService;
	
	@GetMapping("/getAddCoursePage")
	public String getCoursePage(Model model)
	{
		model.addAttribute("course",new Course());
		return "course/addCourse";
	}
	
	@PostMapping("/addCourse")
	public String addCourse(@Valid @ModelAttribute("course") Course course,
			                         BindingResult result)
	{
		if(result.hasErrors())
			return "course/addCourse";
		
		courseService.addCourse(course);
		return "redirect:/getCourses";
	}
	
	@GetMapping("/getCourses")
	public String getCourses(Model model)
	{
		List<Course> courses=courseService.getCourses();
		model.addAttribute("courses", courses);
		
		return "course/courses";
	}
	
	@GetMapping("course/delete/{id}")
	public String deleteCourse(@PathVariable("id") Long id)
	{
		courseService.deleteCourse(id);
		
		return "redirect:/getCourses";
	}
	
	
	@GetMapping("/getUpdate/{id}")
	public String getUpdatePage(@PathVariable("id") Long id,Model model)
	{
		Course course=courseService.getCourse(id);
		model.addAttribute("course", course);
		
		return "course/updateCourse";
		
	}
	
	@PostMapping("/updateCourse")
	public String updateCourse(@Valid @ModelAttribute("course") Course course,
			                    BindingResult result,@RequestParam("id") Long id)
	{
		if(result.hasErrors())
		{
			return "course/updateCourse";
		}
		
		courseService.updateCourse(course,id);
		
		return "redirect:/getCourses";
	}
	
	@GetMapping("/showStudentByCourse/{id}")
	public String showStudentsByCourse(@PathVariable("id") Long id,Model model)
	{
		Course course=courseService.getCourse(id);
		List<Enrollement> enrollement=enrollementService.showByCouse(course);
		model.addAttribute("enrollement", enrollement);
		model.addAttribute("name", course.getCourseName());
		return "course/showStudents";
	}
	
	
}
