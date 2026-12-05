package com.abc;

import java.util.Iterator;

public class New {
	public static void main(String[] args) {
		int [] arr = {2,3,5,9,6,4,7,8,12};
		   int large = arr[0];
		   for (int i = 1; i < arr.length; i++) {
			   if(arr[i]>large) {
				   large=arr[i];
			   }
			
		}
		   int seclarge = arr[0];
		   for (int i = 1; i < arr.length; i++) {
			   if(arr[i]>seclarge && arr[i]<large) {
				   seclarge = arr[i];
			   }
			
		}
		   System.out.println("The largest number in the array" + large);
		   System.out.println("The second largest number in the array" + seclarge);
	}
			
}
	


  