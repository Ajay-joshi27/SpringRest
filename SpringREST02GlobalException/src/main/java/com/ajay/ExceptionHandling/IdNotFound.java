package com.ajay.ExceptionHandling;

public class IdNotFound extends RuntimeException {

	public IdNotFound(String msg) {
		super(msg);
	}

}
