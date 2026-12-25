package org.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.exception.DepartmentAlreadyExistsException;
import org.exception.DepartmentNotFoundException;
import org.exception.EmployeeAlreadyExistsException;
import org.exception.EmployeeNotFoundException;
import org.dto.Department;
import org.dto.Employee;

public class DepartmentEmployeeDao {
	private EntityManagerFactory emf = Persistence.createEntityManagerFactory("onetomany_bi");
	private EntityManager em = emf.createEntityManager();
	private EntityTransaction et = em.getTransaction();

	public void saveDepartment(Department department) {
		Department dbDepartment = em.find(Department.class, department.getDeptId());
		if (dbDepartment == null) {
			et.begin();
			em.persist(department);
			et.commit();
		} else {
			throw new DepartmentAlreadyExistsException();
		}
	}

	public void saveEmployee(Employee employee) {
		Employee dbEmployee = em.find(Employee.class, employee.getEmpId());
		if (dbEmployee == null) {
			et.begin();
			em.persist(employee);
			et.commit();
		} else {
			throw new EmployeeAlreadyExistsException();
		}
	}

	public void findDepartment(int deptId) {
		Department department = em.find(Department.class, deptId);
		if (department != null) {
			System.out.println(department);
		} else {
			throw new DepartmentNotFoundException();
		}
	}

	public void findEmployee(int deptId, int empId) {
		Department department = em.find(Department.class, deptId);
		if (department != null) {
			Employee employee = em.find(Employee.class, empId);
			if (employee != null && employee.getDepartment() != null
					&& employee.getDepartment().getDeptId() == deptId) {
				System.out.println(employee);
			} else {
				throw new EmployeeNotFoundException();
			}
		} else {
			throw new DepartmentNotFoundException();
		}
	}

	public void updateDepartment(int deptId, String newDeptName) {
		Department department = em.find(Department.class, deptId);
		if (department != null) {
			et.begin();
			department.setDeptName(newDeptName);
			et.commit();
		} else {
			throw new DepartmentNotFoundException();
		}
	}

	public void updateEmployee(int deptId, int empId, String newEmpName) {
		Department department = em.find(Department.class, deptId);
		if (department != null) {
			Employee employee = em.find(Employee.class, empId);
			if (employee != null && employee.getDepartment() != null
					&& employee.getDepartment().getDeptId() == deptId) {
				et.begin();
				employee.setEmpName(newEmpName);
				et.commit();
			} else {
				throw new EmployeeNotFoundException();
			}

		} else {
			throw new DepartmentNotFoundException();
		}
	}

	public void deleteDepartment(int deptId) {
		Department department = em.find(Department.class, deptId);
		if (department != null) {
			et.begin();
			em.remove(department);
			et.commit();
		} else {
			throw new DepartmentNotFoundException();
		}
	}

	public void deleteEmployee(int deptId, int empId) { // All associated employees with department also gets deleted
		Department department = em.find(Department.class, deptId);
		if (department != null) {
			Employee employee = em.find(Employee.class, empId);
			if (employee != null && employee.getDepartment() != null
					&& employee.getDepartment().getDeptId() == deptId) {
				et.begin();
				em.remove(employee);
				et.commit();

			} else {
				throw new EmployeeNotFoundException();
			}
		} else {
			throw new DepartmentNotFoundException();
		}
	}

	public void addEmployeetoDepartment(int deptId, Employee employee) {
		Department department = em.find(Department.class, deptId);
		if (department != null) {
			et.begin();
			employee.setDepartment(department);
			em.merge(employee);
			et.commit();
		} else {
			throw new DepartmentNotFoundException();
		}
	}

	public void removeEmployeefromDepartment(int empId) {
		Employee emp = em.find(Employee.class, empId);
		if (emp != null) {
			et.begin();
			emp.setDepartment(null); // If not all the associated employees from that department gets deleted
			em.remove(emp);
			et.commit();

		} else {
			throw new EmployeeNotFoundException();
		}
	}
}
