package com.qa.lab;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

public class PaymentMethodTest{
	
	@Test
	void shouldDispatchToRuntimeImplementation_whenCallingPayViaInterface() {
		PaymentMethod momo = new MomoPayment();
		PaymentMethod card = new CardPayment();
		
		assertEquals("MOMO:100.0", momo.pay(100.0));
		assertEquals("CARD:200.0", card.pay(200.0));
	}
	
	@Test
	void shouldChooseOverloadByCompileTimeType_WhenPassingToAudit() {
		PaymentMethod momoAsInterface = new MomoPayment();
		MomoPayment momoDirect = new MomoPayment();
		PaymentAudit audit = new PaymentAudit();
		
		assertEquals("AUDIT_INTERFACE",audit.record(momoAsInterface));
		assertEquals("AUDIT_MOMO", audit.record(momoDirect));
		
	}
	
	@Test
	void souldThrowException_WhenAmountIsZeroOrNegative() {
		PaymentMethod momo = new MomoPayment();
		assertThrows(IllegalArgumentException.class, () -> momo.pay(0));
		assertThrows(IllegalArgumentException.class, () -> momo.pay(-50));
	}
}