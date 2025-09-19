package com.practice.demo2.SpringDemo.propertyHolder;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class test {
public static void main(String[] args) {
	ApplicationContext ctx = new ClassPathXmlApplicationContext("com/practice/demo2/SpringDemo/propertyHolder/PHconfig.xml");
    MyDAO bean = (MyDAO) ctx.getBean("myDao");
    System.out.println(bean);
}
}
