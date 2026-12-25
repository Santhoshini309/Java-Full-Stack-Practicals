package org.jsp.controller;

import java.util.EmptyStackException;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dao.MobileDao;
import org.jsp.dto.Mobile;

public class MobileController {
	public static void main(String[] args) {

	Mobile mobile = new Mobile();
	mobile.setId(105);
	mobile.setBrandName("Iphone 17");
	mobile.setRam(24);
	mobile.setRom(2048);
	mobile.setCost(8899);
//	
//	
//	MobileDao dao=new MobileDao();
//	dao.saveMobile(mobile);
//	dao.updateMobile(mobile);	
//	dao.findMobile(101);
//  dao.deleteMobile(101);

//	dao.findMobileByBrandName("Iphone");

//	dao.findAllMobiles();

		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("hib_e10");
//		EntityManager entityManager1 = entityManagerFactory.createEntityManager();
//		entityManager1.find(Mobile.class, 101);
//		entityManager1.find(Mobile.class, 102);
//		entityManager1.find(Mobile.class, 101);
//
//		EntityManager entityManager2 = entityManagerFactory.createEntityManager();
//		entityManager2.find(Mobile.class, 101);
//		entityManager2.find(Mobile.class, 102);
//		entityManager2.find(Mobile.class, 101);
		
		
		EntityManager entityManager=entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction=entityManager.getTransaction();
		entityTransaction.begin();
		entityManager.persist(mobile);
		
		entityTransaction.commit();
		
		mobile.setBrandName("AAA");
		
		
		
		

	}
}
