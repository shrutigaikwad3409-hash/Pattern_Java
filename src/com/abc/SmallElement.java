package com.abc;

public class SmallElement {
	public static void main(String[] args) {
		int [] arr = {3,6,9,5,2,4,1};
		int small = arr[0];
		
		for (int i = 1; i < arr.length; i++) {
			if(arr[i]<small) {
				small = arr[i];
			}
			
		}
		int secSmall = arr[0];
		for (int i = 0; i < arr.length; i++) {
			if(arr[i]<secSmall && arr[i]>small) {
				secSmall = arr[i];
			}
				
			
		}
		System.out.println("The smallest element in the array is " + small);
		System.out.println("The Second smallest element in the array is " + secSmall);
	}

}


