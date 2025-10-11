package com.demo.Test;

import java.util.Date;

import com.demo.beans.ContractEmp;
import com.demo.beans.Employee;
import com.demo.beans.SalariedEmp;
public class TestPerson {

	public static void main(String[] args) {
		
SalariedEmp s1 = new SalariedEmp("tarik",new Date(2000,04,8),"HR","Developer",90000); 
SalariedEmp s2 = new SalariedEmp("ousmane",new Date(2004,04,4),"UX","Designer",70000);
System.out.println("net sal="+s1.calculateSal());
ContractEmp c1= new ContractEmp("hardy",new Date(2000,04,4),"HR","Developer",20,2000);
ContractEmp c2 = new ContractEmp("brady",new Date(2000,04,5),"HR","Developer",30,3000);
System.out.println("net sal="+c1.calculateSal());
System.out.println(s1);
System.out.println(s2);
System.out.println(c1);
System.out.println(c2);
	}

}
