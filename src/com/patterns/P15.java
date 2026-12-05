package com.patterns;

public class P15 {
  public static void main(String[] args) {
	int row=7;
	for (int line =1; line<=row; line++) {
		for (int space =1; space<=(row-line); space++) {
			System.out.print(" ");
		}
		for (int ast =1; ast <=line; ast++) {
			if(ast==1||ast==line) {
			System.out.print("* ");
			}
			else {
               System.out.print("  "); 
			}
		}
		System.out.println();
	}
	for (int line =row-1; line>=1; line--) {
		for (int space =1; space<=(row-line); space++) {
			System.out.print(" ");
		}
		for (int ast =1; ast <=line; ast++) {
			if(ast==1||ast==line) {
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
