package com.demos.dao;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.demo.beans.Employee;
import com.demo.comparators.MyNameComparator;
public class EmployeeDaoImpl implements EmployeeDao {
	static List <Employee> elist;
	static {
		elist=new ArrayList<>();
		elist.add(new Employee (106,"pranir",70000,LocalDate.of(2026,12,23)));

		elist.add(new Employee (100,"pratik",50000,LocalDate.of(2026, 02,23)));
		elist.add(new Employee (101,"harodeBhai",80000,LocalDate.of(2021, 05,23)));
		elist.add(new Employee (102,"pratikChikne",30000,LocalDate.of(2028, 05,23)));
		
	}
	@Override
	public boolean save(Employee e) {
		elist.add(e);
		return true;
	}

	@Override
	public List<Employee> findAll() {
		
		return elist;
	}

	@Override
	public Employee findById(int eid) {
		int pos=elist.indexOf(new Employee(eid));
		if(pos!= -1) {
			return elist.get(pos);
		}
		return null;
	}

	@Override
	public boolean removeById(int eid) {
		return elist.remove(new Employee(eid));
	
	}

	/*// 1. Iterate through the entire list
    for (Employee currentEmployee : elist) {
        // 2. Check if the current employee object is not null
        if (currentEmployee != null) {
            
            // 3. CRITICAL: Check if the ID matches the target ID (eid)
            if (currentEmployee.getEid() == eid) {
                
                // 4. Update the salary for the found employee
                currentEmployee.setSal(esal);
                
                // 5. Return true and exit as soon as the update is successful
                return true;
            }
        }
    }*/
	
	@Override
	public boolean updateById(int eid, int esal) {
		for(Employee ea:elist) {
			if(ea!=null) {
				if(ea.getEid()==eid) {
				ea.setSal(esal);
				return true;
				}
				
			}
		}
		return false;
	}

	@Override
	public boolean removeBySal(int esal) {
//		return elist.remove(new Employee(esal));
		return elist.removeIf(emp->emp.getSal()==esal);
//		for(Employee delEmp: elist) {
//			if(delEmp!=null && delEmp.getSal()==esal) {
//				delEmp.setSal(esal);
//				return true;
//			}
//		}
//		return false;
	}

	@Override
	public List<Employee> sortById() {
		List<Employee> temp =new ArrayList<>();
		
		for(Employee e1:elist) {
			temp.add(e1);
		}
		temp.sort(null);
		return temp;
	}

	@Override
	public List<Employee> sortByName() {
		List<Employee> temp=new ArrayList<>();
		for (Employee emp : elist) {
			temp.add(emp);
		}
		temp.sort(new MyNameComparator());
		return temp;
//		Comparator<Employee> c=(o1,o2)->{
//			System.out.println("in compatator");
//			return o1.getEname().compareTo(o2.getEname());
//		};
//		temp.sort(c);
	
	}

}
