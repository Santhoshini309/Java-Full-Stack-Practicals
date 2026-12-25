package org.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class EmployeeController {

	public static void main(String[] args) {

		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("composite_key");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();
		
		
		EmployeeDetails details=new EmployeeDetails();
		details.setId(101);
		details.setEmail("ram@gmail.com");
		details.setNumber(94567890L);
		
		Employee employee=new Employee();
		employee.setName("Ram");
		employee.setSal(100000);
		employee.setEmployeeDetails(details);
		
		entityTransaction.begin();
		entityManager.persist(employee);
		entityTransaction.commit();
		
		
	}

}
