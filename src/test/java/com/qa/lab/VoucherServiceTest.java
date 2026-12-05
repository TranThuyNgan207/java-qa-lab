package com.qa.lab;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class VoucherServiceTest {

	private final VoucherService service = new VoucherService();
	
	@Test
	void shouldApplyDiscount_WhenVoucherIsNewStringObjects() {
		String fromApi = new String(" qa ");
		assertEquals("DISCOUNT_50", service.applyVoucher(fromApi,  "NORMAL"));
	}
	
	@Test
	void shouldNotThrowException_WhenInputsAreNull() {
		assertEquals("NO_DISCOUNT", service.applyVoucher(null,  null));
	}
	
	@Test
	void shouldMatchVietNameseText_RegardlessOfUnicodeForm() {
		String nfc = "Hòa";
		String nfd = "Ho\u0300a";
		
		assertTrue(service.isSameVietnameseText(nfc, nfd));
	}
	
}
