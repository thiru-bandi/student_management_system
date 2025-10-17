package com.sms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sms.entity.Course;
import com.sms.entity.Enrollement;
import com.sms.entity.Student;

public interface EnrollementRepository extends JpaRepository<Enrollement, Long>{

    List<Enrollement> findByStudent(Student student);
    List<Enrollement> findByCourse(Course course);
    Enrollement findByStudentAndCourse(Student student,Course course);
    boolean existsByStudentAndCourse(Student student,Course course);

}
