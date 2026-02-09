package com.example.curdwithJnit.Exception;

public class CustomerAlreadyExistsException extends RuntimeException {

	private String msg;

	public CustomerAlreadyExistsException(String msg) {
		super(msg);
		this.msg = msg;
		System.out.println("param CustomerAlreadyExistsException"+msg);
	}

	public CustomerAlreadyExistsException() {
		System.out.println("CustomerAlreadyExistsException"+this.msg);
	}
}
