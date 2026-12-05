package com.abc;

public class increment {

	public static void main(String[] args) {
		int i =5,j=6;
		int x;
		x=i++ + ++j + ++i;
		System.out.println(x);
		System.out.println(j);
		System.out.println(i);
	}

}
// in pre increment ++i we can increment the vale by 1 and use that incremented value 
