package org.exception;

public class DepartmentNotFoundException extends RuntimeException {
	public DepartmentNotFoundException() {
		super("DEPARTMENT NOT FOUND EXCEPTION");
	}

}
