package com.sms.custom_exception;

public class CoursePresentInEnrolledObjectException extends RuntimeException{

	public CoursePresentInEnrolledObjectException(String message)
	{
		super(message);
	}
}
