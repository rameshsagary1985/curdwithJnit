package com.example.curdwithJnit.Exception;

public class NosuchElementException extends RuntimeException{

	private String msg;

	public NosuchElementException(String msg) {
		super(msg);
		System.out.println("param NosuchElementException"+msg);
		this.msg = msg;
	}

	public NosuchElementException() {
		System.out.println("NosuchElementException"+msg);
	}
}
