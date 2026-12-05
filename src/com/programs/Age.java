package com.programs;

import java.util.Scanner;

public class Age {
		public static void main(String [] args){
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the number:");
			int num =sc.nextInt();
			if(num<0)
			 System.out.println("Invalid Input");
			else if(num<=18) {
				System.out.println("Child");
			}
			else if(num>18 && num<60) {
				System.out.println("Adult");
			}
			else {
				System.out.println("senior citizen");
			}
			sc.close();
		}
}
