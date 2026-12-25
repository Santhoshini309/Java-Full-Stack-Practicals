//by making emf,em,et as static
package org.jsp;

import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Id;
import javax.persistence.Persistence;

@Entity
public class Practice {
	private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("practice");
	private static EntityManager em = emf.createEntityManager();
	private static EntityTransaction et = em.getTransaction();

	@Id
	private int id;
	private String name;
	public static void main(String[] args) {
		System.out.println("Connected");
		Practice p = new Practice();
		p.setId(2);
		p.setName("Ram");
		et.begin();
		em.persist(p);
		et.commit();
		System.out.println("Data inserted successfully");
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		return "Practice [id=" + id + ", name=" + name + "]";
	}
}