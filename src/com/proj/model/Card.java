 package com.proj.model;

public class Card {
	private String cardNumber;
	private int pin;
	private BankAccount account;
	
	public Card(String cardNumber,int pin,BankAccount account){
		this.cardNumber=cardNumber;
		this.pin=pin;
		this.account=account;
	}
	public String getCardNumber() {
		return cardNumber;
	}
	
	public int getPin() {
		return pin;
	}
	
	public BankAccount getAccount() {
		return account;
	}
	
}


