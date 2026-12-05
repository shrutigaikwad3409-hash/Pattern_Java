package com.abc;

import java.util.Iterator;
import java.util.Scanner;

public class For {
    
	 public void trianglePyramid(int rows) {
	
	 
	 for (int line = 1; line <=rows; line++) {
		 for (int space = rows-1; space<= 2*(line-rows); space--) {
			 System.out.print(" ");
		 }
		for (int ast = 1; ast <=line; ast++) {
			System.out.print("* ");
		}	
		System.out.println();
		}
		
	}
		
	public static void main(String[] args) {
		For u = new For();
		u.trianglePyramid(7);
	}
}

