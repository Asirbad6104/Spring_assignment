package com.practice.demo2.SpringDemo.Map;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class test {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("com/practice/demo2/SpringDemo/Map/customerconfig.xml");
		Customer c = (Customer) ctx.getBean("ct");
		System.out.println(c);
		
	}

}
