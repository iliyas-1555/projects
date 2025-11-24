package com.nt.exception;

public class BooksIdNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public BooksIdNotFoundException(String msg) {
		super(msg);
	}
	
	
	
}
