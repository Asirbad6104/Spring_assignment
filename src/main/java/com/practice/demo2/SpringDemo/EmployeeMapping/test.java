package com.practice.demo2.SpringDemo.EmployeeMapping;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext ctx = new ClassPathXmlApplicationContext("com/practice/demo2/SpringDemo/EmployeeMapping/Econfig.xml");
		EmployeeService e1 = (EmployeeService) ctx.getBean("EmployeeService");
		
		
		e1.addEmployee(new Employee(1,"A",100.0,"IT"));
		e1.addEmployee(new Employee(1,"b",98.0,"BT"));
		e1.addEmployee(new Employee(1,"c",103.0,"GT"));
		e1.addEmployee(new Employee(1,"d",107.0,"AT"));
		e1.addEmployee(new Employee(1,"e",110.0,"IT"));
		e1.addEmployee(new Employee(1,"f",83.0,"BT"));
		e1.addEmployee(new Employee(1,"g",101.0,"GT"));
		e1.addEmployee(new Employee(1,"h",99.0,"AT"));
		
		
		
		System.out.println(e1.getEmployeeByDepartMent("AT"));
		System.out.println(e1.getTopPaidEmployee());
		System.out.println(e1.groupByDepartMent());
	}

}
