package com.service;

import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dao.StDaoImp;
import com.entity.Student;

@Service
public class StserviceImp  implements Stservice{
	
	@Autowired
	Student st;
	
	@Autowired
	StDaoImp dao;
	
	Scanner sc = new Scanner(System.in);

	@Override
	public int insert() {
		System.out.println("Inserting data");
		System.out.println("Enter id : ");
		int id=sc.nextInt();
		
		System.out.println("Enter age : ");
		int age = sc.nextInt();
		
		System.out.println("Enter Name : ");
		sc.nextLine();
		String name = sc.nextLine();
		System.out.println("Enter location : ");
		String location = sc.nextLine();
		st.setId(id);
		
		st.setAge(age);
		st.setName(name);
		st.setLocation(location);
	return 	dao.insert(st);
		
	}

	@Override
	public int update() {
		
		System.out.println("Update..");
		System.out.println("Enter id : ");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter Name : ");
		
		String name = sc.nextLine();
		
		st.setId(id);
		st.setName(name);
		return dao.update(st);
	}

	@Override
	public int delete() {
		System.out.println("Deleting ..");
		System.out.println("Enetr id : ");
		int id = sc.nextInt();
		st.setId(id);
		return dao.delete(st);
	}

	@Override
	public Student getDataById() {
		System.out.println("Enter Id : ");
		int id = sc.nextInt();
		st.setId(id);
		
		return dao.getDataById(st);
	}

	@Override
	public List<Student> getAllStudents() {
		List<Student> li = dao.getAllStudents();
		return li;
	}
 
}
