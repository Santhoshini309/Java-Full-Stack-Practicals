package org.controller;

public class DepartmentNotFoundException extends RuntimeException {
	public DepartmentNotFoundException() {
		super("NO DEPARTMENT FOUND");
	}

}
