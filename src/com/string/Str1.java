package com.string;


public class Str1 {
	public static void main(String[] args) {
		String str ="Hello skillio how are you today";
	    String [] h = str.split(" ");
	    
	    h[0]=new StringBuilder(h[0]).reverse().toString();
	    
	    int last = h.length-1;
	    h[last]= new StringBuilder(h[last]).reverse().toString();
	    
	    String temp =h[0];
	    h[0]=h[last];
	    h[last]=temp;
	    
	    for (String word : h) {
			System.out.print(word + " ");
		}
	   
	    
		}
	}

	

		

	

		
	
		


	

