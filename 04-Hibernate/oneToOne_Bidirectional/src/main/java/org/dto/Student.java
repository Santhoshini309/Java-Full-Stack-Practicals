package org.dto;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class Student {
	@Id
	private int sId;
	private String name;
	private int age;
	private String emailId;
	private String gender;
	@OneToOne(cascade = CascadeType.ALL,orphanRemoval = true)
	private BirthCertificate certificate;

	public int getsId() {
		return sId;
	}

	public void setsId(int sId) {
		this.sId = sId;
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

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public BirthCertificate getCertificate() {
		return certificate;
	}

	public void setCertificate(BirthCertificate certificate) {
		this.certificate = certificate;
	}

	@Override
	public String toString() {
		return "Student [sId=" + sId + ", name=" + name + ", age=" + age + ", emailId=" + emailId + ", gender=" + gender
				+ ", certificate=" + certificate + "]";
	}
	
	
	public void printStudent() {
		System.out.println("=====Student Details=====");
		System.out.println("Student ID: "+this.sId);
		System.out.println("Name: "+this.name);
		System.out.println("Age:"+this.age);
		System.out.println("EmailId: "+this.emailId);
		System.out.println("Gender: "+this.gender);
		
	}
	

}
