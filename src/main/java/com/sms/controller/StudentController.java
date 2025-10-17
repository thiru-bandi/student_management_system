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

import com.sms.entity.Enrollement;
import com.sms.entity.Student;
import com.sms.service.EnrollementService;
import com.sms.service.StudentService;
import com.sms.service.implimentation.StudentServiceImplimentation;

import jakarta.validation.Valid;

@Controller
public class StudentController {

    private final StudentServiceImplimentation studentServiceImplimentation;

	@Autowired
	private StudentService studentService;
	
	@Autowired
	private EnrollementService enrollementService;


    StudentController(StudentServiceImplimentation studentServiceImplimentation) {
        this.studentServiceImplimentation = studentServiceImplimentation;
    }
	
	
	@GetMapping("/getStudentPage")
	public String addStudentPage(Model model)
	{
		model.addAttribute("student", new Student());
		return "student/addStudent";
	}
	
	@PostMapping("/addStudent")
	public String addStudent(@Valid @ModelAttribute("student") Student student, BindingResult result)
	{
		
		if(result.hasErrors() )
			return "student/addStudent";
		
		boolean isAdd=studentService.addStudent(student);
		if(!isAdd)
		{
			result.rejectValue("email","error.email","email is already existed");
			return "student/addStudent";
		}
		
		return "student/finishpage";
	}
	
	@GetMapping("/getStudents")
	public String getStudents(Model model)
	{
		List<Student> students=studentService.getStudents();
		model.addAttribute("students", students);
		
		return "student/students";
	}
	
	@GetMapping("student/delete/{id}")
	public String deleteStudent(@PathVariable("id") Long id)
	{
		studentService.deleteStudent(id);
		return "redirect:/getStudents";
	}
	
	
//	to get student object and to show on front end
	@GetMapping("student/edit/{id}")
	public String editStudent(@PathVariable("id") Long id,Model model)
	{
		Student student=studentService.editStudent(id);
	     model.addAttribute("student", student);
	     return "student/updateStudent";
		
	}
	
//	to update student
	
	@PostMapping("/updateStudent")
	public String updateStudent(@Valid @ModelAttribute("student") Student student, BindingResult result)
	{
		
		if(result.hasErrors() )
			return "student/updateStudent";
		
		studentService.updateStudent(student);
		return "redirect:/getStudents";
	}
	
	@GetMapping("/showCoursesByStudent/{id}")
	public String showCourses(@PathVariable("id") Long id,Model model)
	{
		Student student=studentService.getStudentById(id);
		List<Enrollement> enrollement=enrollementService.showByStudent(student);
		model.addAttribute("enrollement",enrollement);
		model.addAttribute("name",student.getName());
		return "student/showCourses";
	}
	
}
