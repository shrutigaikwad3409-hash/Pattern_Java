package com.abc;

public class Account {

	int accNo = 10;
	String accName = "Aman";
	float balance= 0.0f;
	String ifsc = "SBIN000123";

	public Account(int acN, String accName, float blnc, String ifsc) {
		this.accNo = acN;
		this.accName = accName;
		this.balance = blnc;
		this.ifsc = ifsc;
	}

	public Account(int acN, String accName, float blnc) {
		this.accNo = acN;
		this.accName = accName;
		this.balance = blnc;
	}
	
	public Account() {
		
	}

	public Account(String accName, float blnc) {

	}

}
