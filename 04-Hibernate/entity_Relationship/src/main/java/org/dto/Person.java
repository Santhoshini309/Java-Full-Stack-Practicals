package org.dto;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class Person {

	@Id
	private int pId;
	private String name;
	private int age;
	private String emailId;
	@OneToOne(cascade = CascadeType.ALL)
	private Passport passport;

	public int getpId() {
		return pId;
	}

	public void setpId(int pId) {
		this.pId = pId;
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

	public Passport getPassport() {
		return passport;
	}

	public void setPassport(Passport passport) {
		this.passport = passport;
	}

//	@Override
//	public String toString() {
//		return "Person [pId=" + pId + ", name=" + name + ", age=" + age + ", emailId=" + emailId + ", passport="
//				+ passport + "]";
//	}

	// Instead of overriding toString() take a method to print the details
	public void printPerson() {
		System.out.println("-------------------------------------------------------------------------------------");
		System.out.println("===Person===");
		System.out.println("Person Id :" + this.pId);
		System.out.println("Name :" + this.name);
		System.out.println("Age:" + this.age);
		System.out.println("Email Id" + this.emailId);
		this.passport.printPassport();
		System.out.println("---------------------------------------------------------------------------------------");
	}

	@Override
	public String toString() {
		return "Person [pId=" + pId + ", name=" + name + ", age=" + age + ", emailId=" + emailId + ", passport="
				+ passport + "]";
	}
	
	
	

}
