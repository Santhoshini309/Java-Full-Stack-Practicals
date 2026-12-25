package org.controller;

import java.util.ArrayList;
import java.util.List;

import org.dao.DepartmentDao;
import org.dto.Department;
import org.dto.Employee;

public class DepartmentController {
	public static void main(String[] args) {
		DepartmentDao dao=new DepartmentDao();
		
		Employee e1=new Employee();
		e1.seteId(1301);
		e1.setName("Rohit");
		e1.setAge(32);
		e1.setEmailId("rohit@gmail.com");
		e1.setDesignation("Manual Test Engineer");
		
		Employee e2=new Employee();
		e2.seteId(1302);
		e2.setName("Shalini");
		e2.setAge(27);
		e2.setEmailId("shalini@gmail.com");
		e2.setDesignation("Automation Engineer");
		
//		Employee e3=new Employee();
//		e3.seteId(1003);
//		e3.setName("Radhika");
//		e3.setAge(26);
//		e3.setEmailId("radhika@gmail.com");
//		e3.setDesignation("SQL Developer");
		
		List<Employee> list=new ArrayList<Employee>();
		list.add(e1);
		list.add(e2);
//		list.add(e3);
		
		Department d1=new Department();
		d1.setDeptId(20201);
		d1.setDeptName("Testing");
		d1.setLocation("Bangalore");
		d1.setEmployeeList(list);
		
		
//		dao.addEntity(d1);
//		dao.fetchEmp(20201);
		
//		dao.removeEmployee(12121, 1001);
		
		dao.updateEmpDesignation(12121, 1002, "Java Developer");
		
		
		
	}
}
