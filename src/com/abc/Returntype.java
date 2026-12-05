package com.abc;

public class Returntype {
	
	int accountno=77200259;
	String accoutname="Shruti";
	float balance = 205.50f;
	
	public Account getAccount() {
		return new Account();
       }
}
