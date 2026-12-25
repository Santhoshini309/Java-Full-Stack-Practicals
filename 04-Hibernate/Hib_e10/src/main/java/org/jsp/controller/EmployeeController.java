package org.jsp.controller;

import org.jsp.dao.EmployeeDao;
import org.jsp.dto.Employee;

public class EmployeeController {
	public static void main(String[] args) {
		Employee employee=new Employee();
		
		employee.setId(1);;
		employee.setName("Sri");
		employee.setAge(10);
		
		
		EmployeeDao dao = new EmployeeDao();
//		dao.saveEmployee(employee);
//		dao.updateEmployee(employee);
//		dao.findEmployee(1);
		dao.deleteEmployee(1);
	}

}
