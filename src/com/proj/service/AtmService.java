package com.proj.service;

import com.proj.model.BankAccount;

public class AtmService {
	
	public double checkBalance(BankAccount account) {
		return account.getBalance();
	}
	
	public boolean withdraw(BankAccount account, double amount) {
		return account.withdraw(amount);
	}
	
	public void deposite(BankAccount account, double amount) {
		account.deposite(amount);
	}
}
