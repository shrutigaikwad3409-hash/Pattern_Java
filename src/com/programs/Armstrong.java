package com.programs;

import java.util.Scanner;

public class Armstrong{
    public static void main(String[] args) {	
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number:");
		int num = sc.nextInt();
		int originalnum = num;
		int result = 0;
		
		while(num != 0) {
			int digit = num %10;
			result = result*10+digit;
			num = num/10;
		}
		if(result == originalnum) 
			System.out.println(originalnum +"is armstrong number");
		else
			System.out.println(originalnum +"is not armstrong number");
	}
} 
	
	
	

	
	

