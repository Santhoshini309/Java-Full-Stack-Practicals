package org.dto;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Employee {
	@Id
	private int empId;
	private String name;
	private int age;
	private String emailId;
	private String designation;
	
	

	public int getempId() {
		return empId;
	}

	public void seteId(int empId) {
		this.empId = empId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}
	
	public void printEmployee() {
		System.out.println("=====Employee Details=====");
		System.out.println("Emp_ID: "+this.empId);
		System.out.println("Emp_Name: "+this.name);
		System.out.println("Emp_Age: "+this.age);
		System.out.println("Emp_EmailId: "+this.emailId);
		System.out.println("Emp_Designation: "+this.designation);
	}

}
