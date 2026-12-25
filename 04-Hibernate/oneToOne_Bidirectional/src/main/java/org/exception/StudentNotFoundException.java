package org.exception;

public class StudentNotFoundException extends RuntimeException {
	public StudentNotFoundException() {
		super("No student");
	}

}
