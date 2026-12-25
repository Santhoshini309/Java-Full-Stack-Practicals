package org.dto;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class BirthCertificate {
	@Id
	private int cId;
	private String birthTime;
	private String birthDate;
	private String location;
	
	@OneToOne(mappedBy = "certificate")
	private Student student;
	public int getcId() {
		return cId;
	}

	public void setcId(int cId) {
		this.cId = cId;
	}

	public String getBirthTime() {
		return birthTime;
	}

	public void setBirthTime(String birthTime) {
		this.birthTime = birthTime;
	}

	public String getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(String birthDate) {
		this.birthDate = birthDate;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	@Override
	public String toString() {
		return "BirthCertificate [cId=" + cId + ", birthTime=" + birthTime + ", birthDate=" + birthDate + ", location="
				+ location + ", student=" + student + "]";
	}
	
	public void printBirthCertificate() {
		System.out.println("=====Certificate Details=====");
		System.out.println("Certicate Id: "+this.cId);
		System.out.println("Birth Time: "+this.birthTime);
		System.out.println("Birth Date"+this.birthDate);
		System.out.println("Location: "+location);
	}
}










//mappedBy is an attribute used in Hibernate to define the inverse side of a bidirectional association between two entities. 
//It specifies the property in the owning entity that manages the relationship. It helps avoid duplicate relationship mappings and 
//unnecessary foreign keys or join tables.



//
//orphanRemoval is an attribute used in entity relationships to automatically delete a child entity when it is removed or disconnected
//from its parent entity. It is commonly used in One-to-One and One-to-Many relationships.














