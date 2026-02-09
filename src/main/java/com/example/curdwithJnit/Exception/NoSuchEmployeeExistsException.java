package com.example.curdwithJnit.Exception;

public class NoSuchEmployeeExistsException extends RuntimeException{

	/*private String msg;

	public NoSuchCustomerExistsException(String msg) {
		super(msg);
		System.out.println("param NoSuchCustomerExistsException"+msg);
		this.msg = msg;
	}

	public NoSuchCustomerExistsException() {
		System.out.println("NoSuchCustomerExistsException"+msg);
	}*/
	
	private String msg;

	public NoSuchEmployeeExistsException(String msg) {
		super(msg);
		this.msg = msg;
		System.out.println("param NoSuchEmployeeExistsException"+msg);
	}

	public NoSuchEmployeeExistsException() {
		System.out.println("NoSuchEmployeeExistsException"+this.msg);
	}
}