package org.exception;

public class DepartmentAlreadyExistsException extends RuntimeException {
	public DepartmentAlreadyExistsException() {
		super("Department Already Present");
	}

}
