package com.demo.service;

import java.util.Set;

import com.demo.beans.Employee;
import java.util.List;

public interface EmployeeService {

	boolean addEmp();

	Set<Employee> disAll();

	Employee displayById(int id);

	Set<Employee> displayByName(String nm);

	boolean updateBySal(int id, double sal);

	boolean deletedById(int id);

	boolean deleteBySal(double sal);

	Set<Employee> searchBySal(double sal);

	List<Employee> sortBySal();

	List<Employee> sortByName();

	Set<Employee> sortById();

}
