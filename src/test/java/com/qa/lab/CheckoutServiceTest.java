package com.qa.lab;

import static org.junit.jupiter.api.Assertions.assertEquals;
import  org.junit.jupiter.api.Test;

public class CheckoutServiceTest {

	@Test
	void shouldReturnSuccess_WhenGatewayApproves() {
		PaymentGateway fakeOk = new FakePaymentGateway(true);
		CheckoutService service = new CheckoutService(fakeOk);
		
		assertEquals("SUCCESS", service.checkout(200.0));
	}
	
	@Test
	void shouldReturnFailed_WhenGatewayRejects() {
		PaymentGateway fakeFail = new FakePaymentGateway(false);
		CheckoutService service = new CheckoutService(fakeFail);
		
		assertEquals("FAILED", service.checkout(200.0));
	}
	
	@Test
	void shouldReturnInvalidAmount_WhenAmountIsZeroOrNegative() {
		PaymentGateway fake = new FakePaymentGateway(true);
		CheckoutService service = new CheckoutService(fake);
		
		assertEquals("INVALID_AMOUNT", service.checkout(0));
		assertEquals("INVALID_AMOUNT", service.checkout(-50));
	}
}
