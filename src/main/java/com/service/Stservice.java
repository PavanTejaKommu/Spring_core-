package com.service;

import java.util.List;

import com.entity.Student;

public interface Stservice {

	int insert();

	int update();

	int delete();

	Student getDataById();

	List<Student> getAllStudents();

}
