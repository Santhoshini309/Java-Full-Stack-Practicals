package org.jsp.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import org.jsp.dto.Mobile;
import org.jsp.exception.MobileAlreadyExistsException;
import org.jsp.exception.MobileNotFoundException;

public class MobileDao {
	private EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("hib_e10");
	private EntityManager entityManager = entityManagerFactory.createEntityManager();
	private EntityTransaction entityTransaction = entityManager.getTransaction();
	
	public void saveMobile(Mobile mobile) {
		Mobile dbMobile=entityManager.find(Mobile.class, mobile.getId());
		
		if(dbMobile==null) {
			entityTransaction.begin();
			entityManager.persist(mobile);
			entityTransaction.commit();
		}
		else {
			throw new MobileAlreadyExistsException();
		}
	}
	
	public void updateMobile(Mobile mobile) {
		Mobile dbMobile=entityManager.find(Mobile.class, mobile.getId());
		
		if(dbMobile!=null) {
			entityTransaction.begin();
			entityManager.merge(mobile);
			entityTransaction.commit();
		}
		else {
			throw new MobileNotFoundException();
		}
	}
	
	public void findMobile(int id) {
		Mobile mobile=entityManager.find(Mobile.class, id);
		
		if(mobile!=null) {
			System.out.println(mobile);
		}
		else {
			throw new MobileNotFoundException();
		}
	}
	
	public void deleteMobile(int id) {
		Mobile mobile=entityManager.find(Mobile.class, id);
		
		if(mobile!=null) {
			entityTransaction.begin();
			entityManager.remove(mobile);
			entityTransaction.commit();
		}
		else {
			throw new MobileNotFoundException();
		}
		
	}
	
	public void findMobileByBrandName(String brandName){
		//Positional Parameter
//		String sql="SELECT m FROM Mobile m WHERE brandName=?1";
//		Query query=entityManager.createQuery(sql);
//		query.setParameter(1, brandName);
//		Mobile mobile=(Mobile)query.getSingleResult();
//		System.out.println(mobile);
		
		
		//Named Parameter
		String sql="SELECT m FROM Mobile m WHERE brandName=:yourx";
		Query query=entityManager.createQuery(sql);
		query.setParameter("yourx", brandName);
		Mobile mobile=(Mobile)query.getSingleResult();
		System.out.println(mobile);
		
	}
	
	
	public void findAllMobiles() {
		String sql="SELECT m FROM Mobile m";
		Query query=entityManager.createQuery(sql);
		List<Mobile> mobiles=query.getResultList();
		for (Mobile mobile : mobiles) {
			System.out.println(mobile);
		}	
	}
}
