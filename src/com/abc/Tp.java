package com.abc;

public class Tp {
	
	int accNo  ;
	String accName;
	float balance;
	String ifsc;

     
    public static void main(String[] args) {
    	Account raman  = new Account(24132, "Raman" , 85945.88f , "ICICI00012");
    	//System.out.println(raman.ifsc);
    	
    	
    	Account shruti = new Account (558245 , "Shruti" , 8597123f);
    	System.out.println(shruti.ifsc);
    }
}
	   