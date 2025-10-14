package com.demo.dao;
import java.util.Map;
import java.util.HashMap;
public class CourseDaoImpl implements CourseDao{
static Map<String, Integer> hm;
static {
	hm= new HashMap<>();
	hm.put("DAC", 250);
	hm.put("CS", 150);
	hm.put("ECE", 100);
}
@Override
public boolean save(String sub, int no) {
	if(hm.containsKey(sub))
		return false;
	hm.put(sub, no);
	return true;
}
@Override
public Map<String, Integer> findAll() {
	return hm;
}



}
