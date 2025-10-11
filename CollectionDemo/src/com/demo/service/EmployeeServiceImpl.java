package com.demo.service;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

import com.demo.beans.Employee;
import com.demos.dao.EmployeeDao;
import com.demos.dao.EmployeeDaoImpl;

public class EmployeeServiceImpl implements EmployeeService{
private EmployeeDao edao;

public EmployeeServiceImpl() {
	edao= new EmployeeDaoImpl();
}
	@Override
	public boolean addNewEmployee() {
    Scanner sc=new Scanner (System.in);
    System.out.println("enter id");
    int eid= sc.nextInt();
    System.out.println("Enter Name");
    String ename = sc.next();
    System.out.println("Enter SAalary");
    int sal = sc.nextInt();
    System.out.println("Enter Joining Date (dd/MM/yyyy)");
    String dt=sc.next();
    LocalDate ldt = LocalDate.parse(dt,DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    Employee e=new Employee(eid,ename, sal,ldt);
    return edao.save(e);
	}

	@Override
	public List<Employee> displayAll() {

		return edao.findAll();
	}
	
	@Override
	public Employee searchById(int eid) {
		
		return edao.findById(eid);
	}
	@Override
	public boolean deleteById(int eid) {
		return edao.removeById(eid);
	
	}
	@Override
	public boolean updateById(int eid, int esal) {
		return edao.updateById(eid,esal);
		
	}
	@Override
	public boolean deleteBySal(int esal) {
		return edao.removeBySal(esal);

}
	@Override
	public List<Employee> sortById() {
		return edao.sortById();
	}
	@Override
	public List<Employee> sortByName() {
		return edao.sortByName();
	}
}
