package org.exception;

public class StudentNotFoundException extends RuntimeException {
	public StudentNotFoundException() {
		super("STUDENT DOES NOT PRESENT IN DATABASE");
	}

}
