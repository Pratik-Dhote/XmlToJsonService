package com.example.xmljsonservice.exception;

public class InvalidXmlException
        extends RuntimeException {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public InvalidXmlException(String message) {
        super(message);
    }
}