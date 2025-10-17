package com.sms.service.implimentation;

import java.util.List;

import org.hibernate.annotations.Comment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.sms.custom_exception.StudentNotFoundException;
import com.sms.custom_exception.StudentPresentInEnrolledObjectException;
import com.sms.entity.Enrollement;
import com.sms.entity.Student;
import com.sms.repository.StudentRepository;
import com.sms.service.EnrollementService;
import com.sms.service.StudentService;

@Component
public class StudentServiceImplimentation implements StudentService {

	@Autowired
	private StudentRepository studentRepository;
	
	@Autowired
	private EnrollementService enrollementService;

	@Override
	public boolean addStudent(Student student) {
		// TODO Auto-generated method stub
		if(!isMailExist(student.getEmail()))
		{
		  studentRepository.save(student);
		  return true;
		}
		return false;
	}
	
   @Override
public boolean isMailExist(String mail) {

	   
	return studentRepository.existsByEmail(mail);
}
   
   @Override
public List<Student> getStudents() {
	// TODO Auto-generated method stub
	 return studentRepository.findAll();
}
   
   @Override
public void deleteStudent(Long id) {
	// TODO Auto-generated method stub
	   Student student=studentRepository.findById(id).orElseThrow(()->new StudentNotFoundException("these student not present"));
	   
	   List<Enrollement> list=enrollementService.showByStudent(student);
	   
	   if(list.isEmpty())
	studentRepository.deleteById(id);
	   else
		   throw new StudentPresentInEnrolledObjectException("he is taking course so directly we can't remove first remove enrollement for these student");
}
   
   @Override
public Student editStudent(Long id) {
	// TODO Auto-generated method stub
    return	studentRepository.findById(id).get();
}
   
   @Override
public void updateStudent(Student student) {
	// TODO Auto-generated method stub
	studentRepository.save(student);
}
   
   @Override
public Student getStudentById(Long id) {
	// TODO Auto-generated method stub
	return studentRepository.findById(id).orElseThrow(()->new StudentNotFoundException("these student not present"));
}
}
