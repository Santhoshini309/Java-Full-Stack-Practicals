package org.controller;

import org.dao.IdentityDao;
import org.dto.Passport;
import org.dto.Person;

public class EntityMain {
	public static void main(String[] args) {
		// without cascade
//		Passport ps1 = new Passport();
//		ps1.setPassportId(1001);
//		ps1.setPassportNumber("ABC1234K");
//		ps1.setIssueDate("03/03/2006");
//		ps1.setExpiryDate("09/08/2037");
//		ps1.setLocality("Indian");
//
//		Person p1 = new Person();
//		p1.setpId(1);
//		p1.setName("Raju");
//		p1.setAge(22);
//		p1.setEmailId("raju@gmail.com");
//		p1.setPassport(ps1);
//
//		IdentityDao dao = new IdentityDao();
//		dao.addPassport(ps1);
//		dao.addPerson(p1);

		// with cascade
//		Passport ps1 = new Passport();
//		ps1.setPassportId(1002);
//		ps1.setPassportNumber("XYZ7734Q");
//		ps1.setIssueDate("04/11/2001");
//		ps1.setExpiryDate("12/12/2027");
//		ps1.setLocality("Foreign");

		Person p1 = new Person();
//		p1.setpId(3);
//		p1.setName("Ram");
//		p1.setAge(24);
//		p1.setEmailId("ram@gmail.com");
//		p1.setPassport(ps1);

		IdentityDao dao = new IdentityDao();
//		dao.addPerson(p1);
//		dao.remove(1);
//		dao.find(2);
//		dao.findPassport(2);

//		dao.updatePerson(3, "Ram");
		
//		dao.updatePersonEmailAndLocality(2, "rani@gmail.com", "Indian");
		dao.findAll();
	}
}
