package org.controller;

import java.util.ArrayList;
import java.util.List;

import org.dao.TrainerStudentDAO;
import org.dto.Student;
import org.dto.Trainer;

public class TrainerStudentController {
	public static void main(String[] args) {
		// trainers
		Trainer t1 = new Trainer();
		t1.setTid(107);
		t1.setName("John");
		t1.setSubject("Testing");

		Trainer t2 = new Trainer();
		t2.setTid(108);
		t2.setName("Sam");
		t2.setSubject("Selenium");

		List<Trainer> trainers = new ArrayList<Trainer>();
		trainers.add(t1);
		trainers.add(t2);

		// students
		Student s1 = new Student();
		s1.setSid(10);
		s1.setName("J");

		Student s2 = new Student();
		s2.setSid(11);
		s2.setName("K");

		Student s3 = new Student();
		s3.setSid(12);
		s3.setName("L");

		List<Student> students = new ArrayList<Student>();
		students.add(s1);
		students.add(s2);
		students.add(s3);

		TrainerStudentDAO dao = new TrainerStudentDAO();

		// case1: Trainers has Students and Students have Students
		t1.setStudents(students);
		t2.setStudents(students);
		s1.setTrainers(trainers);
		s2.setTrainers(trainers);
		s3.setTrainers(trainers);

//		dao.saveTrainer(t1);
		
		
		
		dao.removeTrainer(107);
		// t2 data also stored

		// case 2:Trainers have Students but Student does not have Trainers
//		t1.setStudents(students);
//		t2.setStudents(students);
//		dao.saveTrainer(t1);
//		dao.saveTrainer(t2);

		// case3:Students have trainers and trainers have students
//		s1.setTrainers(trainers);
//		s2.setTrainers(trainers);
//		s3.setTrainers(trainers);
//		t1.setStudents(students);
//		t2.setStudents(students);
//
//		dao.saveStudent(s1);
		// student s2 and student 3 is stored in the database of <list> and cascade

		// case4: Student has trainers but trainers does not have students
//		s1.setTrainers(trainers);
//		s2.setTrainers(trainers);
//		s3.setTrainers(trainers);

//		dao.saveStudent(s1);
//		dao.saveStudent(s2);
		// student 3 is not stored in the database

//		dao.addStudentToTrainer(101, s3);
//		dao.removeStudentFromTrainer(12);

	}

}
