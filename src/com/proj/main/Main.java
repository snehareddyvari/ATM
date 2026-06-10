package com.proj.main;
import com.proj.model.*;
import com.proj.ui.*;

public class Main {
	public static void main(String args[]) {
		BankAccount account =new BankAccount("ACC12345",5000.0);
		
		Card card = new Card("1234-5678-9999",1234,account);
		
		User user = new User("steve",card);
		
		AtmUi atm = new AtmUi();
		atm.start(user);
	}
	

}
