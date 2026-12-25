package org.jsp;

import java.io.Serializable;

import javax.persistence.Embeddable;

@Embeddable
public class EmployeeDetails implements Serializable{
	private int id;
	private String email;
	private long number;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public long getNumber() {
		return number;
	}
	public void setNumber(long number) {
		this.number = number;
	}
	

}
