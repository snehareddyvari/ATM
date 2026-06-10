package com.proj.service;

import com.proj.model.Card;

public class AuthenticationService {
	
	public boolean validateCardNumber(String enteredCarNumer,Card card) {
		return card.getCardNumber().equals(enteredCarNumer);
	}
	
	public boolean validatePin(int enteredPin,Card card) {
		return card.getPin()==enteredPin;
	}

}
