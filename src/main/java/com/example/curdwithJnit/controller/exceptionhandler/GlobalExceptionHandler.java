package com.example.curdwithJnit.controller.exceptionhandler;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.example.curdwithJnit.Exception.ElementAlreadyExists;
import com.example.curdwithJnit.Exception.ErrorResponse;
import com.example.curdwithJnit.Exception.NosuchElementException;

@ControllerAdvice
public class GlobalExceptionHandler {
	
/*	@ExceptionHandler(value=NoSuchCustomerExistsException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public  @ResponseBody ErrorResponse handleException(NoSuchCustomerExistsException ex)
	{
		System.out.println("This is from global exception handler");
		return new ErrorResponse(HttpStatus.NOT_FOUND.value(),ex.getMessage());
		
	}*/
	
	
	@ExceptionHandler(value=NosuchElementException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
		   public @ResponseBody ErrorResponse handleNosuchElementException(NosuchElementException ex)
		   {
			return new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage());
			   
		   }
	@ExceptionHandler(value=ElementAlreadyExists.class)
	@ResponseStatus(HttpStatus.CONFLICT)
	public  @ResponseBody ErrorResponse handleException(ElementAlreadyExists ex)
	{
		System.out.println("This is from global exception handler ElementAlreadyExists ");
		return new ErrorResponse(HttpStatus.CONFLICT.value(),ex.getMessage());
		
	}
	
	
	
	

}
