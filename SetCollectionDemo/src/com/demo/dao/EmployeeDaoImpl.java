package com.demo.dao;
import java.util.List;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.TreeSet;

import com.demo.beans.Employee;
import java.util.Comparator;

public class EmployeeDaoImpl implements EmployeeDao {
	
	
	static Set<Employee> eset;
	static {
	eset=new HashSet<>();
	eset.add( new Employee (100,"pratik",34567,LocalDate.of(2023,12,12)));
	eset.add( new Employee (101,"harode bhai",74567,LocalDate.of(2023,12,03)));
	eset.add( new Employee (102,"chikne",64567,LocalDate.of(2023,11,04)));
	eset.add( new Employee (103,"shaashank",43567,LocalDate.of(2023,12,12)));

	}
	@Override
	public boolean save(Employee e) {
		return eset.add(e);
	}
	@Override
	public Set<Employee> findAll() {
		return eset;
	}
	@Override
	public Employee findById(int id) {
		for(Employee e:eset) {
			if(e.getEid()==id) {
				return e;
			}
		}
		return null;
	}
	@Override
	public Set<Employee> displayByName(String nm) {
		Set<Employee> es= eset.stream()
				.filter(e->e.getEname()
						.equals(nm))
				.collect(Collectors.toSet());
		
			if(es.size()>0)	{
				return es;
			}
			return null;
	}
	@Override
	public boolean modifyBySal(int id, double sal) {
		for (Employee e:eset) {
			if(e!=null && e.getEid()==id) {
				e.setEsal(sal);
				return true;
			}
		}
		return false;
	}
	@Override
	public boolean deleteById(int id) {
		return eset.remove(new Employee(id));
	
	}
	@Override
	public boolean deleteBySal(double sal) {
		return eset.removeIf(e->e.getEsal()==sal);
	}
	@Override
	public Set<Employee> searchBySal(double sal) {
		Set<Employee> ese=new HashSet<>();
		for(Employee e:eset) {
			if(e.getEsal()==sal) {
				ese.add(e);
				return ese;
			}
		}
		return null;
	}
	@Override
	public List<Employee> sortBySal() {
		Comparator<Employee> csal=(o1,o2)->{
			System.out.println("");
			return (int)(o1.getEsal()-o2.getEsal());
		};
		
		List <Employee> elist=new ArrayList<>();
		for(Employee e:eset) {
			elist.add(e);
		}
		elist.sort(csal);	
		return elist;
		
	}
	@Override
	public List<Employee> sortByName() {
		Comparator<Employee> csort=(o1,o2)->{
			return (int)(o1.getEname().compareTo(o2.getEname()));
		};
		List<Employee> elis =new ArrayList<>();
		for(Employee e:eset){
			elis.add(e);
		}
		elis.sort(csort);
		return elis;
	}
	@Override  //11
	public Set<Employee> sortById() {
		Set<Employee> ese=new TreeSet<>();
		for(Employee e:eset) {
			ese.add(e);
		}
		
		return ese;
	}
	
}
