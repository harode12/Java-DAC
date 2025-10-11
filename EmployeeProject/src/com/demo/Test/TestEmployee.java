package com.demo.Test;
import java.util.Date;
import java.util.Scanner;

import com.demo.beans.ContractEmp;
import com.demo.beans.Employee;
import com.demo.beans.SalariedEmp;




public class TestEmployee {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("1. salaried emp \n 2. contract ");
		int choice =sc.nextInt();
		Employee e1=null;
		Employee e2=null;
		switch(choice) {
		case 1:
			e1=new SalariedEmp("tarik",new Date(2000,04,8),"HR","Developer",90000);
			e2=new SalariedEmp("ousmane",new Date(2004,04,4),"UX","Designer",70000);

			break;
		case 2:
			e1=new ContractEmp("hardy",new Date(2000,04,4),"HR","Developer",20,2000);
			e2=new ContractEmp("brady",new Date(2000,04,5),"HR","Developer",30,3000);

			break;
		case 3:
			System.out.println("thank you for visiting");
			
			break;
		}
		
		System.out.println("net sal ="+e1.calculateSal());
		System.out.println("net sal ="+e2.calculateSal());

	}

}
