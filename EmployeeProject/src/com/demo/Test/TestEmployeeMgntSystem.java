package com.demo.Test;

import java.util.Scanner;

import com.demo.beans.Employee;
import com.demo.service.EmployeeService;


public class TestEmployeeMgntSystem {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int choice =0;
		do {
		System.out.println("1.add new Employee \n 2. display all");
		System.out.println("3. display by id \n 4. change sal or charges");
		System.out.println("5.display salaried employee \n 6. display contract employee");
		System.out.println("7.search by name \n 8. calculate net salary \n 9. exit \n choice");
		choice =sc.nextInt();
		switch(choice) {
		case 1:
			System.out.println("1. salaried \n 2. contract emp");
			int ch=sc.nextInt();
			boolean status=EmployeeService.addnewEmployee(ch);
			if(status)
				System.out.println("added successfully");
			else
				System.out.println("Error:not added");
			break;
			
		case 2:  //Display all
			EmployeeService.displayAll();
			break;
			
		case 3: // Display by id
			System.out.println("enter Id");
			String id=sc.next();
			Employee e =EmployeeService.searchById(id);
			if(e!=null) {
			System.out.println(e);
			}else {
				System.out.println("not found");
			}
			break;
			
		case 4://change sal or charges
			System.out.println("enter id to modify");
			 id=sc.next();
			System.out.println("enter charges/sal to modify");
			Double charges=sc.nextDouble();
			status=EmployeeService.modifyById(id,charges);
			if(status) {
				System.out.println("modifies successful");
			}
			else {
				System.out.println("Error :");
			}
			break;
		case 5:  //display salaried employee
			EmployeeService.displaySalariedEmp();
			break;
			
		case 6:  //display contract employee
			EmployeeService.displayContractEmp();
			break;
		case 7://search by name
			System.out.println("Enter Name");
			String nm= sc.next();
			
			Employee emp = EmployeeService.searchByName(nm);
			if(emp!= null) 
			{
			System.out.println(emp);
			}else 
			{
			System.out.println("not found");
			}
			break;
			
		case 8://calculate net salary
			System.out.println("1. salaried \n 2. contract emp");
		     ch= sc.nextInt();
		     EmployeeService.calculateSalaries(ch);
			
			
		}

		}while(choice!=9);
	}

}
