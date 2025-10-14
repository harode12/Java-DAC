package com.demos.test;
import java.util.Scanner;
import java.util.List;
import com.demo.beans.Employee;

import com.demo.service.EmployeeService;
import com.demo.service.EmployeeServiceImpl;


public class TestEmployeeManagementSystem {

	public static void main(String[] args) {
	
		Scanner sc =new Scanner(System.in);
        EmployeeService eservice =new EmployeeServiceImpl();
		int choice =0;
		do {
			System.out.println("1. add new employee\n 2. display all\n3. search by id");
			System.out.println("4. Search by name\n 5. update sal\n6. delete by id\n7. delete by salary\n");
			System.out.println("8. sort by name \n 9. sort by id\n10. exit\n choice: ");
			choice=sc.nextInt();
			
			switch(choice) {
			
			case 1->{
				boolean status=eservice.addNewEmployee();
				if(status) {
					System.out.println("added successfully");
				}
				else {
					System.out.println("not found");
				}
			
			}
			case 2->{
				List<Employee> lis= eservice.displayAll();
				lis.forEach(System.out::println);
				
			}
			case 3->{
				System.out.println("enter id for serach");
				int eid=sc.nextInt();
				Employee e=eservice.searchById(eid);
				if(e!=null) {
					System.out.println(e);
				}else {
					System.out.println("not found");
				}
				
				
			}
			case 4->{
				System.out.println("Enter id for Remove");
				int eid=sc.nextInt();
				boolean status= eservice.deleteById(eid);
				if(status) {
					System.out.println("deleted successfully");
				}else {
					System.out.println("not found");
				}
			}
			case 5->{//update sal
				System.out.println("enter id to update sal");
				int eid=sc.nextInt();
				System.out.println("enter the updated sal");
				int esal=sc.nextInt();
				boolean status=eservice.updateById(eid,esal);
				if(status) {
					System.out.println("updates successfully");
				}
				else {
					System.out.println("id not found");
				}
				
			}
			case 7->{  //7. delete by salary
				System.out.println("Enter salary for Remove");
				int esal=sc.nextInt();
				boolean status= eservice.deleteBySal(esal);
				if(status) {
					System.out.println("deleted successfully");
				}else {
					System.out.println("not found");
				
			}
			
			}
			case 8->{
				List<Employee> lst=eservice.sortByName();
				lst.forEach(System.out::println);
				
			}
			case 9->{
				List<Employee> elist=eservice.sortById();
				elist.forEach(System.out::println);
			}
			}
			
		}while(choice!=10);
	}

}
