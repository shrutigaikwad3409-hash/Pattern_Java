package com.string;

public class Revs {

	public static void main(String[] args) {
		String s = "hello Skillio How are You";
		String [] seprate = s.split(" ");
		
		for (int part = 0; part < seprate.length; part++) {
			String h = seprate[part];
			String rev = "";
			
			for (int i =h.length()-1;i>=0;i--) {
				rev = rev +h.charAt(i);
			}
			System.out.print(rev + " ");
		
		}
		   part[0] = part[4];
	}
		
	}
		
	


		

	
	

