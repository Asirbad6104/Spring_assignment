package com.practice.demo2.SpringDemo.set;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class test {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("com/practice/demo2/SpringDemo/set/carconfig.xml");
		CarDealer Car =(CarDealer) ctx.getBean("Car");
		System.out.println("Car DEaler:" + Car.getName());
		System.out.println("Models :"+Car.getModels().getClass());
	}

}
