# 🎓 Student Management System

A full-stack **Spring Boot** web application built using **Thymeleaf**, **Spring Data JPA**, and **MySQL** to manage students, courses, and enrollments efficiently.

---

## 🚀 Features

✅ **Student Management**
- Add, update, delete, and view students  
- Each student can enroll in multiple courses  

✅ **Course Management**
- Add, update, delete, and view courses  
- Each course can have multiple students  

✅ **Enrollment Management**
- Manage the relationship between students and courses  
- View all courses for a specific student  
- View all students enrolled in a specific course  
- Remove a student from a course or remove a course from a student  

✅ **Global Exception Handling**
- User-friendly error pages for exceptions  
- Centralized error handling using `@ControllerAdvice`  

---

## 🛠️ Technologies Used

| Layer | Technology |
|-------|-------------|
| Backend | Spring Boot |
| View | Thymeleaf, HTML, CSS, Bootstrap |
| ORM | Spring Data JPA |
| Database | MySQL |
| Build Tool | Maven |
| IDE | Eclipse / IntelliJ IDEA |

---

## ⚙️ Entity Relationships

**Student ↔ Course**  
- Relationship: Many-to-Many  
- Managed via an `Enrollment` entity (join table)  

**Entities:**
- `Student`
- `Course`
- `Enrollment`

---

## 📁 Project Structure
src/main/java/com/sms/
├── SmsApplication.java
│
├── controller/
│   ├── CourseController.java
│   ├── EnrollmentController.java
│   ├── PublicPageController.java
│   └── StudentController.java
│
├── custom_exception/
│   ├── CourseNotFoundException.java
│   ├── CoursePresentInEnrolledObject.java
│   ├── GlobalExceptionHandler.java
│   ├── StudentNotFoundException.java
│   └── StudentPresentInEnrolledObject.java
│
├── entity/
│   ├── Course.java
│   ├── Enrollment.java
│   └── Student.java
│
├── repository/
│   ├── CourseRepository.java
│   ├── EnrollmentRepository.java
│   └── StudentRepository.java
│
├── service/
│   ├── CourseService.java
│   ├── EnrollmentService.java
│   └── StudentService.java
│
└── service/implementation/
    ├── CourseServiceImplementation.java
    ├── EnrollmentServiceImplementation.java
    └── StudentServiceImplementation.java

src/main/resources/
├── static/                # (CSS, JS, Images if any)
├── templates/             # Thymeleaf templates
│   ├── index.html
│   ├── student.html
│   ├── course.html
│   ├── enrollment.html
│   ├── viewCourses.html
│   └── error.html
└── application.properties
enrollementController.java
   
