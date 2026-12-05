package com.patterns;

public class P11 {
	public static void main(String[] args) {
		int row=5;
		for (int line =row; line>=1; line--) {
			for (int space =1; space <=2*(row-line); space++) {
				System.out.print(" ");
			}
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
