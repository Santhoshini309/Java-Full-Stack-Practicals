package org.dao;

import java.util.Iterator;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import org.dto.Passport;
import org.dto.Person;
import org.exception.PassportNotAssociatedException;
import org.exception.PersonNotFoundException;

public class IdentityDao {
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("entity_rel");
	EntityManager em = emf.createEntityManager();
	EntityTransaction tran = em.getTransaction();

	public void addPerson(Person person) {
		tran.begin();
		em.persist(person);
		tran.commit();
	}

	// If we dont use cascade
//	public void addPassport(Passport passport) {
//		tran.begin();
//		em.persist(passport);
//		tran.commit();
//	}

	public void find(int pID) {
		Person ps = em.find(Person.class, pID);
		if (ps != null) {
			ps.printPerson();
		} else {
			throw new PersonNotFoundException();
		}
	}

	public void remove(int pId) {
		Person ps = em.find(Person.class, pId);
		if (ps != null) {
			tran.begin();
			em.remove(ps);
			tran.commit();
		} else {
			throw new PersonNotFoundException();
		}
	}

	public void findPassport(int pId) {
		Person ps = em.find(Person.class, pId);
		if (ps != null) {
			if (ps.getPassport() != null) {
				ps.getPassport().printPassport();
			} else {
				throw new PassportNotAssociatedException();
			}
		} else {
			throw new PersonNotFoundException();
		}
	}

	public void updatePerson(int pId, String newName) {
		Person person = em.find(Person.class, pId);
		if (person != null) {
//			//with detach and merge
//			tran.begin();
//			// Detaching he Entity from the current persistence context
//			em.detach(person);
//			person.setName(newName);
//			// Merging the Modified Entity
//			em.merge(person);
//			tran.commit();

			// without detach and merge
			/*
			 * In an updation operation,If the Managed Entity is not being Detached then any
			 * changes made to the Managed Entity will be identified by the Hibernate and
			 * Changes get applied automatically (even without calling merge())
			 * Mandatory:---Transaction should begin and commit
			 */
			tran.begin();
			person.setName(newName);
			tran.commit();

		} else {
			throw new PersonNotFoundException();
		}
	}

	public void updatePersonEmailAndLocality(int pId, String newEmail, String newLocality) {
		Person person = em.find(Person.class, pId);
		if (person != null) {
			tran.begin();
			person.setEmailId(newEmail);
			person.getPassport().setLocality(newLocality);
			tran.commit();
		} else {
			throw new PersonNotFoundException();
		}
	}

	public void findAll() {
		String query = "SELECT p FROM Person p";
		Query q = em.createQuery(query);
		List<Person> list = q.getResultList();
		for (Person p : list) {
			System.out.println(p);
		}
	}
}
