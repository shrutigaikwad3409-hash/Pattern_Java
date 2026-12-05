package com.abc;

public class Square {
	public static void main(String[] args) {
		int rows =5;
		int cols =5;
		for (int line = 1; line <=rows; line++) {
	    	 for (int space =1;space<=cols;space++) {
			if (line==1 || line==rows || space==1 || space==cols) 
				System.out.print("* ");
			else 
				System.out.print("  ");
			}	 
		System.out.println();
	     }
	}

}
