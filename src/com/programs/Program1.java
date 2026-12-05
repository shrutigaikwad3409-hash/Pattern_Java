package com.programs;

import java.util.Iterator;

public class Program1 {
	//find duplicates in array
	    public static void main(String[] args) {
	    int [] arr = {2,3,3,3,5,6,9,6,2,8,7,4,1,6,6};
	     System.out.println("Duplicate Elements are :");
	         for (int i = 0; i<arr.length;i++) {
	        	 boolean alreadyPrinted = false;
	        	 for (int k = 0; k < i; k++) {
	        		 if(arr[i]==arr[k]) {
	        			 alreadyPrinted = true;
	        			 break;				
	        		 }
	        	 }
	             if(alreadyPrinted) {
	            	 continue;
	             }
	             for (int j = i+1; j < arr.length; j++) {
					if(arr[i]==arr[j]) {
						System.out.println(arr[i]);
						break;
					}
	             }
	    }
    }
}	    
	         
				
	        	 
				
			
				

	    
