package com.practice.demo2.SpringDemo.annotation;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class test {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("com/practice/demo2/SpringDemo/annotation/aconfig.xml");
	    Patient p1 = (Patient) ctx.getBean("Patient");
	    System.out.println(p1);
	    ctx.registerShutdownHook();
	    
		
	}

}
