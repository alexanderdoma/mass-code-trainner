package com.alexanderdoma.thymeleafproject.exceptions;

public class ProductNotFoundException extends Exception {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -6480306162528465196L;

	public ProductNotFoundException() {
		super();
	}
	
	public ProductNotFoundException(String msg) {
		super(msg);
	}
	
	public ProductNotFoundException(String msg, Throwable cause) {
		super(msg, cause);
	}
}
