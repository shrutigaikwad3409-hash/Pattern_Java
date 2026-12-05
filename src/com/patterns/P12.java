package com.patterns;

public class P12 {
	public static void main(String[] args) {
		int row=5;
		for (int line =1; line<=row; line++) {
			for (int space =1; space<=(row-line); space++) {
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
