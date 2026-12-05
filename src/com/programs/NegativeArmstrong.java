package com.programs;

import java.util.Scanner;
public class NegativeArmstrong {

	    public static void main(String[] args) {
	    	Scanner sc = new Scanner(System.in);
	        System.out.print("Enter the number: ");
	        int num = sc.nextInt();
	        boolean isNegative = (num < 0);
	        int org = num;
	        int result = 0;

	        while (num != 0) {
	            int digit = num % 10;
	            result = result + (digit * digit * digit);
	            num = num / 10;
	        }

	        if (!isNegative && result == org)
	            System.out.println(org + " is an Armstrong number.");
	        else
	            System.out.println(org + " is not an Armstrong number.");
	    }
	}

