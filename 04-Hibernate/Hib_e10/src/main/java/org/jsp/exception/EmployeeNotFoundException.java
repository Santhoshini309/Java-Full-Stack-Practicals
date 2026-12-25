package org.jsp.exception;

public class EmployeeNotFoundException extends RuntimeException {
	public EmployeeNotFoundException() {
		System.out.println("No employee");
	}

}
