package com.abc;

import java.util.Scanner;

public class me{
	
	public static void main(String[] args){
	   Scanner sc = new Scanner(System.in);
	   System.out.println("Enter the number:");
	   int num = sc.nextInt();
	   int originalno = num;
	   int result = 0;
	   
	   while(num != 0) {
		   int digit = num%10;
	       result = result + (digit*digit*digit);
	       num = num/10;
	   }

	   if(result==originalno)
		   System.out.println(originalno + "the given number is armstrong");
		   else
		 System.out.println(originalno +  "The given number is not armstrong");
	   
    	 
     }
}
