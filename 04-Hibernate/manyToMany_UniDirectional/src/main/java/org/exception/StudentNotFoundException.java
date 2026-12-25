package org.exception;

public class StudentNotFoundException extends RuntimeException {
	public StudentNotFoundException() {
		super("STUDENT NOT PREENT IN DATABASE");
	}

}
