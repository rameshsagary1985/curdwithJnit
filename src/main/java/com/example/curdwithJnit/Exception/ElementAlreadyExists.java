package com.example.curdwithJnit.Exception;

public class ElementAlreadyExists extends RuntimeException{

	private String msg;

	public ElementAlreadyExists(String msg) {
		super(msg);
		System.out.println("param ElementAlreadyExists"+msg);
		this.msg = msg;
	}

	public ElementAlreadyExists() {
		System.out.println("ElementAlreadyExists"+msg);
	}
}
