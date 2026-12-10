package com.dao;

import java.util.List;

import com.entity.Student;

public interface StDao {

	int insert(Student st);

	int update(Student st);

	int delete(Student st);

	Student getDataById(Student st);

	List<Student> getAllStudents();

}
