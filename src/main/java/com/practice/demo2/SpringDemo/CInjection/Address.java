package com.practice.demo2.SpringDemo.CInjection;

public class Address {
	private int hno;
	private int StreetNo;
	public int getHno() {
		return hno;
	}

	public void setHno(int hno) {
		this.hno = hno;
	}

	
	public int getStreetNo() {
		return StreetNo;
	}

	public void setStreetNo(int streetNo) {
		StreetNo = streetNo;
	}
	
	@Override
	public String toString() {
		return "Address [hno=" + hno + ", StreetNo=" + StreetNo + "]";
	}

	
	
}
