package com.practice.demo2.SpringDemo;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class test {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("com/practice/demo2/SpringDemo/config.xml");
		Employye emp = (Employye) ctx.getBean("emp");
		System.out.println("Employee Id : "+emp.getId());
		System.out.println("Employee name :"+emp.getName());
	}

}
