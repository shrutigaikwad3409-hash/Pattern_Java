package com.patterns;

public class P9 {
 public static void main(String[] args) {
	 int row=5;
		for (int line =row; line>=1 ;line--) {
			for (int ast =1; ast <=line; ast++) {
				if(ast==1||ast==line||line==row) {
					System.out.print("* ");
				}
				else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
}
}
