package org.dao;

import java.util.ArrayList;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.dto.Student;
import org.dto.Trainer;
import org.exception.StudentAlreadyExistsException;
import org.exception.StudentNotFoundException;
import org.exception.TrainerAlreadyExistsException;
import org.exception.TrainerNotFoundException;

public class TrainerStudentDAO {
	private EntityManagerFactory emf = Persistence.createEntityManagerFactory("manytomany_bi");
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

	public void saveStudent(Student student) {
		Trainer dbTrainer = em.find(Trainer.class, student.getSid());
		if (dbTrainer == null) {
			et.begin();
			em.persist(student);
			et.commit();

		} else {
			throw new StudentAlreadyExistsException();
		}
	}

	public void addStudentToTrainer(int tid, Student student) {
		Trainer trainer = em.find(Trainer.class, tid);
		if (trainer != null) {
			List<Student> students = trainer.getStudents();
			if (students == null) {
				students = new ArrayList<Student>();
			}
			// Trainer has Student
			students.add(student);


			List<Trainer> trainers = student.getTrainers();
			if (trainers == null) {
				trainers = new ArrayList<Trainer>();
			}

			// Student has a Trainer
			trainers.add(trainer);
			student.setTrainers(trainers);
			et.begin();
			em.merge(trainer);
			
			et.commit();
		} else {
			throw new TrainerNotFoundException();
		}
	}

	public void removeStudentFromTrainer(int sid) {
		Student student = em.find(Student.class, sid);
		if (student != null) {
			List<Trainer> trainers = student.getTrainers();
			if (trainers != null && !trainers.isEmpty()) {
				// remove Trainer has Student
				for (Trainer trainer : trainers) {
					List<Student> students = trainer.getStudents();
					if (students.contains(student)) {
						students.remove(student);
					}
				}

				// Student has Traitor
				student.setTrainers(null);
				et.begin();
				em.merge(student);
				em.remove(student);
				et.commit();
			} else {
				et.begin();
				em.remove(student);
				et.commit();
			}
		} else {
			throw new StudentNotFoundException();
		}
	}
	
	
	
	
	
	public void removeTrainer(int trainerId) {
	    et.begin();

	    Trainer trainer = em.find(Trainer.class, trainerId);

	    if (trainer != null) {
	        trainer.setStudents(null);
	        em.remove(trainer);
	    } else {
	        throw new TrainerNotFoundException();
	    }

	    et.commit();
	}
}
