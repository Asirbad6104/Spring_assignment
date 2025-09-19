package com.practice.demo2.SpringDemo.Map;

import java.util.Properties;

public class Customer {
	
	private int id;
	private Properties products;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	
	
	@Override
	public String toString() {
		return "Customer [id=" + id + ", products=" + getProducts() + "]";
	}
	public Properties getProducts() {
		return products;
	}
	public void setProducts(Properties products) {
		this.products = products;
	}
	
	
	
}
