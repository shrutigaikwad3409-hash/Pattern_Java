

package com.string;

public class Rev {
	public static void main(String[] args) {
	 String s = "Hello Skillio";
	 String[] parts = s.split(" ");
     
	 for (int part = 0; part < parts.length; part++) {
		String h = parts[part];
		String rev = " ";
		
		for (int i = h.length()-1;i>=0;i--) {
			rev = rev+ h.charAt(i);
		}
			System.out.print(rev +" ");
		}
	}
}
