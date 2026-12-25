package org.dto;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class Department {
	@Id
	private int deptId;
	private String deptName;
	private String location;
	@OneToMany(cascade = CascadeType.ALL,orphanRemoval = true)
	private List<Employee> list;

	public int getDeptId() {
		return deptId;
	}

	public void setDeptId(int deptId) {
		this.deptId = deptId;
	}

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public List<Employee> getEmployeeList() {
		return list;
	}

	public void setEmployeeList(List<Employee> list) {
		this.list = list;
	}
	
	
	public void printDepartment() {
		System.out.println("=====Department Details=====");
		System.out.println("DEPT_ID: "+this.deptId);
		System.out.println("DEPT_NAME: "+this.deptName);
		System.out.println("LOCATION: "+this.location);
		
	}
	

}
