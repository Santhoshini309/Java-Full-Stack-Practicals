package org.controller;

import java.util.ArrayList;
import java.util.List;

import org.dao.TrainerStudentDAO;
import org.dto.Student;
import org.dto.Trainer;

public class TrainerStudentController {
	public static void main(String[] args) {
		Student s1=new Student();
		s1.setSid(1);
		s1.setSname("Anu");
		
		Student s2=new Student();
		s2.setSid(2);
		s2.setSname("Bunny");
		
		Student s3=new Student();
		s3.setSid(3);
		s3.setSname("John");
		
		List<Student> students=new ArrayList<Student>();
		students.add(s1);
		students.add(s2);
		students.add(s3);
		
		Trainer t1=new Trainer();
		t1.setTid(101);
		t1.setTname("Kavya");
		t1.setSubject("Java");
		t1.setStudents(students);
		
		
		Trainer t2=new Trainer();
		t2.setTid(102);
		t2.setTname("Bunny");
		t2.setSubject("Python");
		t2.setStudents(students);
		
		Trainer t3=new Trainer();
		t3.setTid(103);
		t3.setTname("Vani");
		t3.setSubject("SQL");
		
		TrainerStudentDAO dao=new TrainerStudentDAO();
//		dao.saveTrainer(t1);
//		dao.saveTrainer(t2);
//		dao.saveTrainer(t3);
		
//		dao.findTrainer(101);
		
		Student s=new Student();
		s.setSid(4);
		s.setSname("Bhanu");
		
//		dao.addStudent(s,101);
		
		dao.removeTrainer(103);
				
	}

}
