package com.alexanderdoma.thymeleafproject.exceptions;

public class ProductException extends Exception{

	/**
	 * 
	 */
	private static final long serialVersionUID = -5876506168033275503L;
	
	public ProductException() {
		super();
	}
	
	public ProductException(String msg) {
		super(msg);
	}
	
	public ProductException(String msg, Throwable cause) {
		super(msg, cause);
	}
}
