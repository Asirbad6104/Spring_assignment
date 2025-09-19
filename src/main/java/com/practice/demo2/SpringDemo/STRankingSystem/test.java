package com.practice.demo2.SpringDemo.STRankingSystem;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext ctx = new ClassPathXmlApplicationContext("com/practice/demo2/SpringDemo/STRankingSystem/Sconfig.xml");
		StudentService st = (StudentService) ctx.getBean("studentService");
		
		List<Student> Students = new ArrayList<>();
		
	    Students.add(new Student(3, "A", 85));
	    Students.add(new Student(4, "B", 98));
	    Students.add(new Student(5, "c", 87));
	    Students.add(new Student(6, "D", 100));
	    
	    st.printStudentRankings(Students);
		

	}

}
