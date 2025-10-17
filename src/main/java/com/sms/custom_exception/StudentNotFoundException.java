package com.sms.custom_exception;

public class StudentNotFoundException extends RuntimeException {

	public StudentNotFoundException(String message)
	{
		super(message);
	}
}
