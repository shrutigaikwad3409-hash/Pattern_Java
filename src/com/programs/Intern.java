package com.programs;

public class Intern {
	
	public static void main(String[] args) {
		int row =5;
		for (int i = row; i>=row; i--) {
			for (int j = 1; j <= row-i; j++) {
				System.out.print(" ");
			}
			for (int ast = 1; ast <=i; ast++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}

}
