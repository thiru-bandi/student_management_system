package com.sms.custom_exception;

public class CourseNotFoundException extends RuntimeException {

	public CourseNotFoundException(String message)
	{
		super(message);
	}
}
