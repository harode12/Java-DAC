package com.demo.beans;

import java.time.LocalDate;
import java.util.Objects;

public class Employee implements Comparable<Employee>{
	private int eid;
	private String ename;
	private double esal;
	private LocalDate dbt;
	
	public Employee() {
		super();
	}

	public Employee(int eid) {
		super();
		this.eid = eid;
	}

	public Employee(int eid, String ename, double esal, LocalDate dbt) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.esal = esal;
		this.dbt = dbt;
	}

	public int getEid() {
		return eid;
	}

	public void setEid(int eid) {
		this.eid = eid;
	}

	public String getEname() {
		return ename;
	}

	public void setEname(String ename) {
		this.ename = ename;
	}

	public double getEsal() {
		return esal;
	}

	public void setEsal(double esal) {
		this.esal = esal;
	}

	public LocalDate getDbt() {
		return dbt;
	}

	public void setDbt(LocalDate dbt) {
		this.dbt = dbt;
	}

	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", ename=" + ename + ", esal=" + esal + ", dbt=" + dbt + "]";
	}

	@Override
	public int hashCode() {
		System.out.println("in hash code method"+eid);
		return eid;
	}

	@Override
	public boolean equals(Object obj) {
		System.out.println("in equals method "+this.eid+"----------"+((Employee)obj).eid);
		return this.eid==((Employee)obj).eid;
	}

	@Override
	public int compareTo(Employee o) {
		System.out.println("in comare to method"+this.eid +"-------"+o.eid);
		return this.eid-o.eid;
	}
	
}
