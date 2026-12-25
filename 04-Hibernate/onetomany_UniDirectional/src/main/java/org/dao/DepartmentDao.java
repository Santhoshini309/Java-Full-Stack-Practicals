package org.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.controller.DepartmentNotFoundException;
import org.controller.EmployeeNotFoundException;
import org.dto.Department;
import org.dto.Employee;

public class DepartmentDao {
	EntityManagerFactory factory = Persistence.createEntityManagerFactory("onetomany_uni");
	EntityManager em = factory.createEntityManager();
	EntityTransaction tran = em.getTransaction();

	public void addEntity(Department department) {
		tran.begin();
		em.persist(department);
		tran.commit();
	}

	public void fetchEmp(int deptId) {
		Department dept = em.find(Department.class, deptId);
		if (dept != null) {
			List<Employee> list = dept.getEmployeeList();
			System.out.println("=====" + dept.getDeptName() + " DEPARTMENT ===========");
			for (Employee e : list) {
				e.printEmployee();
			}
		} else {
			throw new DepartmentNotFoundException();
		}
	}

	public void removeEmployee(int deptId, int empId) {
		Department dept = em.find(Department.class, deptId);
		if (dept != null) {
			List<Employee> list = dept.getEmployeeList();
			Employee emp = null;
			for (Employee e : list) {
				if (e.getempId() == empId) {
					emp = e;
					break;
				}
			}
			if (emp != null) {
				tran.begin();
				dept.getEmployeeList().remove(emp);
				emp.printEmployee();
				tran.commit();

			} else {
				throw new EmployeeNotFoundException();
			}

		} else {
			throw new DepartmentNotFoundException();
		}
	}
	
	
	public void updateEmpDesignation(int deptId, int empId,String newDesignation) {
		Department dept = em.find(Department.class, deptId);
		if (dept != null) {
			List<Employee> list = dept.getEmployeeList();
			boolean flag=true;
			for (Employee e : list) {
				if (e.getempId() == empId) {
					tran.begin();
					e.setDesignation(newDesignation);
					flag=false;
					tran.commit();
					break;
					
				}
			}
			if(flag) {
				throw new EmployeeNotFoundException();
			}

		} else {
			throw new DepartmentNotFoundException();
		}
	}

}









//public void updateEmpDesignation(int deptId, int empId, String newDesignation) {
//    Department dept = em.find(Department.class, deptId);
//    if (dept != null) {
//        List<Employee> list = dept.getEmployeeList();
//        Employee emp = null;
//        for (Employee e : list) {
//            if (e.getempId() == empId) {
//                emp = e;
//                break;
//            }
//        }
//        if (emp != null) {
//            tran.begin();
//            emp.setDesignation(newDesignation);
//            tran.commit();
//            System.out.println("Employee Designation Updated Successfully");
//        } else {
//            throw new EmployeeNotFoundException();
//        }
//    } else {
//        throw new DepartmentNotFoundException();
//    }
//}








