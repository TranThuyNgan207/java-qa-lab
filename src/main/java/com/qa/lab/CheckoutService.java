package com.qa.lab;

public class CheckoutService {
	private final PaymentGateway gateway;
	
	public CheckoutService(PaymentGateway gateway) {
		this.gateway = gateway;
	}
	
	String checkout(double amount) {
		if(amount <= 0) {
			return "INVALID_AMOUNT";
			}
		boolean ok = gateway.charge(amount);
		if (ok == true) {
			return "SUCCESS";
		}
		else { return"FAILED";
		}
}
}
