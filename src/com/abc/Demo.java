package com.abc;

import java.util.Scanner;

public class Demo{
	public static  void main(String[] args){
    	 Scanner sc = new Scanner(System.in);
    	 System.out.println("menu card: ");
    	 System.out.println("1.Pizza ");
    	 System.out.println("2.Paratha ");
    	 System.out.println("Enter your dish: ");
    	 int dish = sc.nextInt();
    	  switch(dish){
    		  case 1:
    		  System.out.println("Pizza Order");
    		  break;
    		  case 2:
    		  System.out.println("Paratha Order");
    		  break;
    		  default:
    		  System.out.println("Invalid dish");
    	 
     }
}
}





