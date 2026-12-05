package com.abc;

import java.util.Scanner;

public class ATM {
	
	float balance =8900;
	int pin =6666;
	
	public  void withdraw() {
		Scanner sc = new Scanner(System.in);
		int attempt = 3;
		System.out.println("enter the amount:");
		int ammount= sc.nextInt();
		
		
		while(attempt!=0) {
			System.out.println("enter the pin number:");
			int pin = sc.nextInt();
			if(this.pin==pin) 
				System.out.println("enter the pin");
			else
				System.out.println("Invalid pin number:");
			 attempt--;
		}
	
	if(attempt==0) {
		throw new CardBlockException();
	}
  }
	
	public static void main(String[] args) {
		new ATM().withdraw();
	}
	}
	

