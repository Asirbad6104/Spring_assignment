package com.practice.demo2.SpringDemo.CInjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ApplicationContext ctx = new ClassPathXmlApplicationContext("com/practice/demo2/SpringDemo/CInjection/CIconfig.xml");
		Employee e1 = (Employee) ctx.getBean("employee");
		
		System.out.println(e1);
	}

}
