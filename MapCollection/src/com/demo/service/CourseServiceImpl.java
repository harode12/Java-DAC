package com.demo.service;
import java.util.Map;
import java.util.Scanner;
import com.demo.dao.CourseDao;
import com.demo.dao.CourseDaoImpl;

public class CourseServiceImpl implements CourseService{
private CourseDao cdao;

public CourseServiceImpl() {
	super();
	this.cdao=new CourseDaoImpl();
}

@Override
public boolean addNewCourse() {
	Scanner sc= new Scanner(System.in);
	System.out.println("enter the Subject");
	String sub = sc.next();
	System.out.println("enter No. of Student");
	int no= sc.nextInt();
	return cdao.save(sub,no);
}

@Override
public Map<String, Integer> displayAll() {

	return cdao.findAll();
}


}
