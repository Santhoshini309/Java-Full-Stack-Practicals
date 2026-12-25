package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Employee;
import org.jsp.dto.Employee;
import org.jsp.exception.EmployeeAlreadyExistsException;
import org.jsp.exception.EmployeeNotFoundException;
import org.jsp.exception.EmployeeAlreadyExistsException;
import org.jsp.exception.EmployeeNotFoundException;

public class EmployeeDao {
	private EntityManagerFactory emf = Persistence.createEntityManagerFactory("practice");
	private EntityManager em = emf.createEntityManager();
	private EntityTransaction et = em.getTransaction();

	public void saveEmployee(Employee employee) {
		Employee dbEmployee = em.find(Employee.class, employee.getId());

		if (dbEmployee == null) {
			et.begin();
			em.persist(employee);
			et.commit();
		} else {
			throw new EmployeeAlreadyExistsException();
		}
	}

	public void updateEmployee(Employee employee) {
		Employee dbEmployee = em.find(Employee.class, employee.getId());

		if (dbEmployee != null) {
			et.begin();
			em.merge(employee);
			et.commit();
		} else {
			throw new EmployeeNotFoundException();
		}
	}

	public void findEmployee(int id) {
		Employee employee = em.find(Employee.class, id);

		if (employee != null) {
			System.out.println(employee);
		} else {
			throw new EmployeeNotFoundException();
		}
	}

	public void deleteEmployee(int id) {
		Employee employee = em.find(Employee.class, id);

		if (employee != null) {
			et.begin();
			em.remove(employee);
			et.commit();
		} else {
			throw new EmployeeNotFoundException();
		}

	}
}
