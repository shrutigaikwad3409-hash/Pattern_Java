package com.programs;

import java.util.Iterator;
import java.util.Scanner;

public class Collegue {
	
	
	public static void main(String[] args) {
		int [] arr = {2,4,9,15,12,19,67,35,3,-4,-8};
		System.out.println("Single digits in array:");
		 for (int i = 2; i*i <arr.length;i++) {
			 if(arr[i] % i==0)
				 System.out.println(arr[i]);
			 
			
		}
			
		
	}
}
		
		

		
	
