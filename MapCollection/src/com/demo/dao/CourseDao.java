package com.demo.dao;

import java.util.Map;

public interface CourseDao {

	boolean save(String sub, int no);

	Map<String, Integer> findAll();

}
