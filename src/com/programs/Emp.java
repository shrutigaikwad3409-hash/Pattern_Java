package com.programs;

public class Emp {
	int rollNo;
	String sName;
	float marks;
	
	Emp(int rNo,String sNm,float mrk){
		this. rollNo=rNo;
		this. sName = sNm;
		this. marks = mrk;
	}
	
	public static void main(String[] args) {
		Emp e = new Emp(28,"Shruti",8.9f);
		Emp n = new Emp(74,"Najiya",9.8f);
		System.out.println(e.rollNo);
		System.out.println(e.sName);
		System.out.println(e.marks);
		System.out.println(n.rollNo);
		System.out.println(n.sName);
		System.out.println(n.marks);
	}
}