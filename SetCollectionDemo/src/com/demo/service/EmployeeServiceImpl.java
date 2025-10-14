package com.demo.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Set;
import com.demo.beans.Employee;
import com.demo.dao.EmployeeDao;
import com.demo.dao.EmployeeDaoImpl;
import java.util.Scanner;
import java.util.List;

public class EmployeeServiceImpl implements EmployeeService{
		private EmployeeDao edao;

		public EmployeeServiceImpl() {
			super();
			this.edao=new EmployeeDaoImpl();
			
		}

		@Override
		public boolean addEmp() {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter id");
			int id =sc.nextInt();
			System.out.println("Enter name ");
			String nm=sc.next();
			System.out.println("Enter Salary");
			double sal=sc.nextDouble();
			System.out.println("Enter Date (dd/mm/yyyy)");
			String dbt=sc.next();
			LocalDate ldt=LocalDate.parse(dbt,DateTimeFormatter.ofPattern("dd/MM/yyyy"));
			Employee e=new Employee(id,nm,sal,ldt);
			
			return edao.save(e);
		}

		@Override
		public Set<Employee> disAll() {
			// TODO Auto-generated method stub
			return edao.findAll();
		}

		@Override
		public Employee displayById(int id) {
			// TODO Auto-generated method stub
			return edao.findById( id);
		}

		@Override
		public Set<Employee> displayByName(String nm) {
			return edao.displayByName(nm);
		
		}

		@Override
		public boolean updateBySal(int id, double sal) {
			// TODO Auto-generated method stub
			return edao.modifyBySal(id,sal);
		}

		@Override
		public boolean deletedById(int id) {
			
			return edao.deleteById(id);
		}

		@Override
		public boolean deleteBySal(double sal) {
			return edao.deleteBySal(sal);
		}

		@Override
		public Set<Employee> searchBySal(double sal) {
			return edao.searchBySal(sal);
		}

		@Override
		public List<Employee> sortBySal() {
			return edao.sortBySal();
		}

		@Override
		public List<Employee> sortByName() {
			// TODO Auto-generated method stub
			return edao.sortByName();
		}

		@Override
		public Set<Employee> sortById() {
			return edao.sortById();
		}
}
