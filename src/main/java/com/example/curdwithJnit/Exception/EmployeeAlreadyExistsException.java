package com.example.curdwithJnit.Exception;


public class EmployeeAlreadyExistsException extends RuntimeException {
	
	private String msg;

	public EmployeeAlreadyExistsException(String msg) {
		super(msg);
		this.msg = msg;
	}
	public EmployeeAlreadyExistsException()
	{
		
	}

}
