package com.example.curdwithJnit.Exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponse {
	private int statuscode;
	private String msg;
	public ErrorResponse(String msg) {
		super();
		this.msg = msg;
	}
	/*public ErrorResponse(HttpStatus notFound, String message) {
		// TODO Auto-generated constructor stub
		this.msg = msg;
		this.statuscode=statuscode;
	}*/
	

}
