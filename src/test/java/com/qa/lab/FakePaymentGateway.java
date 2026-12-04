package com.qa.lab;

public class FakePaymentGateway implements PaymentGateway {
	private final boolean simulatedResult;
	
	public FakePaymentGateway(boolean simulatedResult) {
		this.simulatedResult = simulatedResult;;
	}
	
	@Override
	public boolean charge(double amount) {
		return simulatedResult;
	}
}
