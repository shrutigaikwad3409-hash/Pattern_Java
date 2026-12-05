package com.programs;

import java.util.Iterator;
import java.util.Scanner;



public class Duplicasii {
	public static void main(String[] args) {
	 int [] arr = {2,3,9,6,5,8,3,2,1,3};
	  System.out.println("Array after removing duplicate index:");
	  
	  for (int i = 0; i < arr.length; i++) {
		  boolean isDuplicate = false;
		  
		   for (int j = 0; j < i; j++) {
			if(arr[i]==arr[j]) {
				isDuplicate = true;
			}
		}
		   if(!isDuplicate) {
			   System.out.print(arr[i] + " ");
		   }
		
	}
	}
   }
	
 


				


