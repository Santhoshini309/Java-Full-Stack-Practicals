package org.jsp.exception;

public class EmployeeAlreadyExistsException extends RuntimeException {
	public EmployeeAlreadyExistsException() {
		System.out.println("Employee Already exists");
	}

}
