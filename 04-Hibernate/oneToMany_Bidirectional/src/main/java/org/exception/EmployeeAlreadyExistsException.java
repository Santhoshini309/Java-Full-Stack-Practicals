package org.exception;

public class EmployeeAlreadyExistsException extends RuntimeException {
	public EmployeeAlreadyExistsException() {
		super("EMPLOYEE ALREADY EXISTS");
	}

}
