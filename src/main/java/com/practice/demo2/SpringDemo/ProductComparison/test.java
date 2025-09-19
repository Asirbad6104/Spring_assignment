package com.practice.demo2.SpringDemo.ProductComparison;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class test {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("com/practice/demo2/SpringDemo/ProductComparison/Pconfig.xml");
		ProductService p1 = (ProductService) ctx.getBean("ProductService");
		p1.addProduct(new Products(1,"C" ,100));
		p1.addProduct(new Products(2,"A" ,98));
		p1.addProduct(new Products(3,"D" ,105));
		p1.addProduct(new Products(4,"B" ,99));
		
		
		System.out.println(p1.getProductSortedByName());
		System.out.println(p1.getProductSortedByprice());
		
		
	}

}
