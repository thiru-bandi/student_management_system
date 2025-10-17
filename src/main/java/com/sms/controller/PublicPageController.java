package com.sms.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PublicPageController {

	@GetMapping("/")
	public String getDashBord()
	{
		return "index";
	}
	
	@GetMapping("/studentsPage")
	public String studentsPage()
	{
		return "student/students";
	}
	
	@GetMapping("/coursePage")
	public String coursePage()
	{
		return "course/courses";
	}
}
