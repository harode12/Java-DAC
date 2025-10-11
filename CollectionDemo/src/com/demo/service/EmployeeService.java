package com.demo.service;

import java.util.List;

import com.demo.beans.Employee;

public interface EmployeeService {
	boolean addNewEmployee();
	
	List<Employee> displayAll();
    Employee searchById(int eid);
    boolean deleteById(int eid);

	boolean updateById(int eid, int esal);

	boolean deleteBySal(int esal);



	

	List<Employee> sortById();

	List<Employee> sortByName();


}
