package com.practice.demo2.SpringDemo.CInjection.ambiguity;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ApplicationContext ctx = new ClassPathXmlApplicationContext("com/practice/demo2/SpringDemo/CInjection/ambiguity/adiconfig.xml");
		
		Addition a1 = (Addition) ctx.getBean("addition");
		System.out.println(a1);
	}

}
