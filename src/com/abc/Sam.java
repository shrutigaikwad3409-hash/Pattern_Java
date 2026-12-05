package com.abc;

import java.util.Arrays;



public class Sam {
	
	public static void main(String[] args) {
      int[] arr1= {10,20,30,40,50,60};
      int[]  arr2= {40,20,100,10,25,90};
      int[]  arr3= {30,200,21,50,60};
        
        for (int i = 0; i < arr1.length; i++) {
			for (int j = 0; j < arr2.length; j++) {
				if(arr1[i]==arr2[j])
		
				for (int j2 = 0; j2 < arr3.length; j2++) {
					if(arr1[i]==arr3[j2])
						System.out.println(arr1[i]);
				}	   
			}
		}
	}
}

       
		
	
