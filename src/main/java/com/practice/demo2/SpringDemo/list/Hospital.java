package com.practice.demo2.SpringDemo.list;

import java.util.List;

public class Hospital {
	private String name;
	private List<String> dept;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<String> getDept() {
		return dept;
	}

	public void setDept(List<String> dept) {
		this.dept = dept;
	}
	public void display() {
		System.out.println(name);
		System.out.println(dept);
	}
}
