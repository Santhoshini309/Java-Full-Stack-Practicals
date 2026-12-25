package org.exception;

public class StudentAlreadyExistsException extends RuntimeException {
	public StudentAlreadyExistsException() {
		super("STUDENT ALREADY PRESENT IN DATABASE");
	}

}
