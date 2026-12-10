package com.coders.SpringJDBC;

import java.util.List;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import com.entity.Student;
import com.service.StserviceImp;

public class App {
	public static void main(String[] args) {
		
		System.out.println("Hello World!");
		
	  ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("com/config/xml/config.xml");
	 System.out.println("Config file uploaded");
	 
	  StserviceImp service = context.getBean(StserviceImp.class);
	
	  
	List<Student> st =  service.getAllStudents();
	for(Student s : st) {
		System.out.println(s);
	}
	  
	  context.close();
	}
}
	 
//	  Student st=  service.getDataById();
//	  System.out.println(st);
	  
	// int rows= service.insert();
	  
		 //int rows = service.delete();
//		 int rows = service.update();
//		 System.out.println(rows+"Rows effected..");

	  




//JdbcTemplate template =  context.getBean(JdbcTemplate.class);
//System.out.println("template got");
//
//int rows= template.update("insert into jdbc values(?,?,?,?)",101,"Teja",23,"Hyd");
//System.out.println(rows+"Rows effected");
// context.close();
