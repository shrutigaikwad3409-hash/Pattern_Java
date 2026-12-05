package com.patterns;

public class P19 {
	public static void main(String[] args) {
		int row=5;
		for (int line =1; line <=row; line++) {
			for (int ast =1; ast <=line; ast++) {
				if(ast==1||ast==line||line==row) {
				System.out.print("* ");
			}else {
				System.out.print("  ");
			}	
			}
			for (int ast =1; ast<=2*(row-line); ast++) {
				System.out.print("  ");
			}
			for (int ast =1; ast<=line; ast++) {
				if(ast==1||ast==line||line==row) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		for (int line =row-1; line>=1; line--) {
			for (int ast =1; ast <=line; ast++) {
				if(ast==1||ast==line||line==row) {
				System.out.print("* ");
			}else {
				System.out.print("  ");
			}	
			}
			for (int ast =1; ast<=2*(row-line); ast++) {
				System.out.print("  ");
			}
			for (int ast =1; ast<=line; ast++) {
				if(ast==1||ast==line||line==row) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}			
			}
			System.out.println();
		}
	}
}
