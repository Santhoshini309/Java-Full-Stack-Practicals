package org.controller;

public class EmployeeNotFoundException extends RuntimeException {
	public EmployeeNotFoundException(){
		super("EMPLOYEE NOT FOUND");
	}

}
