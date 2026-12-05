package com.abc;

import java.util.HashSet;
import java.util.Iterator;


public class Str {
	
		public static void main(String[] args) {
			  int [] arr= {5,3,2,1,0,4,3,3,3,0};
			HashSet hs=new HashSet();
			
			for (int i = 0; i < arr.length; i++) {
				if(!hs.add(i)) {
					System.out.println(hs);
				}
			}
		}
}
