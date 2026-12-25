package org.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.dto.Student;
import org.dto.Trainer;

import org.exception.TrainerAlreadyExistsException;
import org.exception.TrainerNotFoundException;

public class TrainerStudentDAO {
	private EntityManagerFactory emf = Persistence.createEntityManagerFactory("manytomany_uni");
	private EntityManager em = emf.createEntityManager();
	private EntityTransaction et = em.getTransaction();

	public void saveTrainer(Trainer trainer) {
		Trainer dbTrainer = em.find(Trainer.class, trainer.getTid());
		if (dbTrainer == null) {
			et.begin();
			em.persist(trainer);
			et.commit();

		} else {
			throw new TrainerAlreadyExistsException();
		}
	}

	public void findTrainer(int tid) {
		Trainer trainer = em.find(Trainer.class, tid);
		if (trainer != null) {
			System.out.println(trainer);
		} else {
			throw new TrainerNotFoundException();
		}
	}

	public void addStudent(Student student, int tid) {
		Trainer t = em.find(Trainer.class, tid);
		if (t != null) {
			t.getStudents().add(student);
			et.begin();
			em.persist(t);
			et.commit();
		} else {
			throw new TrainerNotFoundException();
		}
	}

	public void removeTrainer(int tid) {
		Trainer t = em.find(Trainer.class, tid);
		if (t != null) {

			et.begin();
			em.remove(t);
			et.commit();

		} else {
			throw new TrainerNotFoundException();
		}
	}

}
