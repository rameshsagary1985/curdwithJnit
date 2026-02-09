package com.example.curdwithJnit.Exception;

public class NoSuchCustomerExistsException extends RuntimeException{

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

	public NoSuchCustomerExistsException(String msg) {
		super(msg);
		this.msg = msg;
		System.out.println("param NoSuchCustomerExistsException"+msg);
	}

	public NoSuchCustomerExistsException() {
		System.out.println("NoSuchCustomerExistsException"+this.msg);
	}
}