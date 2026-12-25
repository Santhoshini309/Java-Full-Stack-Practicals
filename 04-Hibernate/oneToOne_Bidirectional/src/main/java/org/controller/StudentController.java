package org.controller;

import org.dao.Student_Dao;
import org.dto.BirthCertificate;
import org.dto.Student;
//import org.dto.Student;

public class StudentController {
	public static void main(String[] args) {
		Student_Dao dao = new Student_Dao();

		BirthCertificate bc1 = new BirthCertificate();
		bc1.setcId(2222);
		bc1.setBirthTime("2:2 AM");
		bc1.setBirthDate("2/2/2002");

		bc1.setLocation("Hyd");

		Student s1 = new Student();
		s1.setsId(102);
		s1.setName("Chotu");
		s1.setAge(22);
		s1.setEmailId("chotu@gmail.com");
		s1.setGender("Male");
		s1.setCertificate(bc1);
		dao.addStudent(s1);
//
//		bc1.setStudent(s1);
//		s1.setCertificate(bc1);
//
//
//		dao.findBirthCertificate(101);
//		dao.findStudent(1111);

//		dao.setNewCertificate(101, bc1);// when we use orphan removal we remove the existing certificate and assign a
										// new certificate to it
//		dao.findStudent(1111);    we will get null pointer exception if we dont use orphan removal bcz we assigned a new certificate to student and this existing certificate has no associated student
		
//		dao.setNameByCertificate(3333, "Tillu");
//		dao.setBirthDateByStudent(101, "12/12/2005");
//		dao.findAll();
		
//		dao.removeStudentAndAssociatedCertificate(101);
		
//		dao.removeCertificateAndStudent(5555);
	}

}
