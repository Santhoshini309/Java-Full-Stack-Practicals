package org.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import org.dto.BirthCertificate;
import org.dto.Student;
import org.exception.CertificateNotFoundException;
import org.exception.StudentNotFoundException;

public class Student_Dao {

	private EntityManagerFactory factory = Persistence.createEntityManagerFactory("onetoonebi_rel");
	private EntityManager em = factory.createEntityManager();
	private EntityTransaction tran = em.getTransaction();

	public void addStudent(Student student) {
		tran.begin();
		em.persist(student);
		tran.commit();
	}

//	public void addBirthCertificate(BirthCertificate bc) {
//		tran.begin();
//		em.persist(bc);
//		tran.commit();
//	}

	public void findBirthCertificate(int sId) {
		Student student = em.find(Student.class, sId);
		if (student != null) {
			System.out.println(student.getName());
			student.getCertificate().printBirthCertificate();
		} else {
			throw new StudentNotFoundException();
		}

	}

	public void findStudent(int cId) {
		BirthCertificate certificate = em.find(BirthCertificate.class, cId);
		if (certificate != null) {
			certificate.getStudent().printStudent();
		} else {
			throw new CertificateNotFoundException();
		}

	}

	public void setNewCertificate(int sId, BirthCertificate newCertificate) {
		// Get the Student using sId
		Student student = em.find(Student.class, sId);
		// Get the certificate of the current student
		BirthCertificate exCertificate = student.getCertificate();
		tran.begin();
		// Set the existing certificate to null(remove existing certicate)
		student.setCertificate(null);
		// Remove the association of ex-Certificate with the student
		exCertificate.setStudent(null);
		// Set the student with new-certificate
		student.setCertificate(newCertificate);
		// Associate new certificate with the current student
		newCertificate.setStudent(student);
		tran.commit();
	}

	public void setNameByCertificate(int cId, String newName) {
		BirthCertificate bc = em.find(BirthCertificate.class, cId);
		if (bc != null) {
			Student student = bc.getStudent();
			tran.begin();
			student.setName(newName);
			tran.commit();

		} else {
			throw new CertificateNotFoundException();
		}

	}

	public void setBirthDateByStudent(int sId, String newBirthDate) {
		Student student = em.find(Student.class, sId);
		if (student != null) {
			BirthCertificate bc = student.getCertificate();
			tran.begin();
			bc.setBirthDate(newBirthDate);
			tran.commit();
		} else {
			throw new StudentNotFoundException();
		}
	}

	public void findAll() {
		String query = "SELECT s FROM Student s";
		Query q = em.createQuery(query);
		List<Student> list = q.getResultList();
		for (Student st : list) {
			st.printStudent();
			st.getCertificate().printBirthCertificate();
			System.out.println("==============================================");
		}
	}

	public void removeStudentAndAssociatedCertificate(int sId) {
		Student student = em.find(Student.class, sId);
		if (student != null) {
			BirthCertificate bc = student.getCertificate();

			student.setCertificate(null);
			bc.setStudent(null);

			tran.begin();
			em.remove(student);
			tran.commit();
		} else {
			throw new StudentNotFoundException();
		}
	}

	public void removeCertificateAndStudent(int cId) {
		BirthCertificate certificate = em.find(BirthCertificate.class, cId);
		if (certificate != null) {
			Student student = certificate.getStudent();
			student.setCertificate(null);
			certificate.setStudent(null);

			tran.begin();
			em.remove(student);
			tran.commit();
		} else {
			throw new CertificateNotFoundException();
		}
	}
}
