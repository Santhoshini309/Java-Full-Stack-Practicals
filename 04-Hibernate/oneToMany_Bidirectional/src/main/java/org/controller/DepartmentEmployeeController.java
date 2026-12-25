package org.controller;

import java.util.ArrayList;
import java.util.List;

import org.dao.DepartmentEmployeeDao;
import org.dto.Department;
import org.dto.Employee;

public class DepartmentEmployeeController {
	public static void main(String[] args) {
		DepartmentEmployeeDao dao = new DepartmentEmployeeDao();

		Department department = new Department();
		department.setDeptId(20);
		department.setDeptName("Testing");

		Employee emp1 = new Employee();
		emp1.setEmpId(201);
		emp1.setEmpName("Sita");

		Employee emp2 = new Employee();
		emp2.setEmpId(202);
		emp2.setEmpName("Ram");

		Employee emp3 = new Employee();
		emp3.setEmpId(203);
		emp3.setEmpName("Hanu");

		List<Employee> employees = new ArrayList<Employee>();
		employees.add(emp1);
		employees.add(emp2);
		employees.add(emp3);

		// Case 1 : Department has Employee and Employee has Department
//		department.setList(employees);
//		emp1.setDepartment(department);
//		emp2.setDepartment(department);
//		emp3.setDepartment(department);
//		
//		dao.saveDepartment(department);

		// Case 2: Department has Employee but Employee does not has Department
//		department.setList(employees);
//		dao.saveDepartment(department);

		// Case 3: Employee has Department and Department has Employee

//		emp1.setDepartment(department);
//		emp2.setDepartment(department);
//		emp3.setDepartment(department);
//		department.setList(employees);
//		dao.saveEmployee(emp1);

		// Case 4 : Employee has Department but department does not have employee

//		emp1.setDepartment(department);
//		emp2.setDepartment(department);
//		emp3.setDepartment(department);
//		dao.saveEmployee(emp1);
//		dao.saveEmployee(emp2);
//		dao.saveEmployee(emp3);

//		dao.findDepartment(40);
//		dao.findEmployee(10, 201);

//		dao.updateDepartment(30, "Analytics");
//		dao.updateEmployee(30, 207, "Jasmine");

//		dao.deleteDepartment(40);
//		dao.deleteEmployee(30, 209);

//		Employee emp = new Employee();
//		emp.setEmpId(109);
//		emp.setEmpName("Bhavya");

		dao.addEmployeetoDepartment(20, emp3);
 
//		dao.removeEmployeefromDepartment(201);

	}

}
