package com.sms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "course")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Course {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="course_id")
	private Long id;
	
	@NotBlank(message = "course name is required")
	private String courseName;
	
	@NotNull(message = "please enter cost of course")
	private int cost;
	
	
	
	
	@Size(min = 10, message = "enter description greater than 10")
	private String description;
	
	
	
	@NotBlank(message = "enter duration")
	private String duration;



	@Override
	public String toString() {
		return "id=" + id + ", courseName=" + courseName;
	}
	
	
}
