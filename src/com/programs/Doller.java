package com.patterns;

public class Doller {
	public static void main(String[] args) {
		String s="programming";
		String n=s;
		for (int i = 0; i <s.length(); i++) {
			boolean alp=false;
			for (int j =i+1; j <s.length(); j++) {
				if(s.charAt(i)==s.charAt(j)) {
					alp=true;
					break;
				}
			}
			if(alp) {
				n=n.replace(s.charAt(i) + "", "$");
			}	
				}
				System.out.print(n);
			}
	
	}


