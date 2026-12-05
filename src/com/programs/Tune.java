package com.programs;

import java.util.Iterator;
import java.util.Scanner;

public class Tune{
	 

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of an array:");
	    int size = sc.nextInt();
	    int [] arr = new int[size];
	    int sum =0;
	    System.out.println("Enter array Elements");
	    for (int i = 0; i < size; i++) {
	    	arr[i]=sc.nextInt();
	    }	
	    System.out.println("The sum of array is");
	    for (int i =0;i<size;i++) {
	    	sum = sum + arr[i];
	    }
	    	System.out.print(sum);		
		
	    
	}
}

		



