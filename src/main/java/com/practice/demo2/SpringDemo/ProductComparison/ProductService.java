package com.practice.demo2.SpringDemo.ProductComparison;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

public class ProductService {
	
	Map<Integer , Products> myProduct =  new HashMap<>();
 	public void addProduct(Products product) {
 		myProduct.put(product.getId(),product);
		
	}
	public TreeSet<Products> getProductSortedByprice() {
		
		TreeSet<Products> byPrice = new TreeSet<>((s1,s2) -> {
			return Double.compare(s2.getPrice(),s1.getPrice());
		});
		
		byPrice.addAll(myProduct.values());
		return byPrice;
			
	}
	
	public TreeSet<Products> getProductSortedByName() {
		TreeSet<Products> byName = new TreeSet<>((s1,s2) -> {
			return s1.getName().compareTo(s2.getName());
		});
		
		byName.addAll(myProduct.values());
		return byName;
	}

}
