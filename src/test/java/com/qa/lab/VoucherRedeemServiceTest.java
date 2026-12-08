package com.qa.lab;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.time.ZoneId;
import org.junit.jupiter.api.Test;

public class VoucherRedeemServiceTest {
	
	private final VoucherRedeemService service = new VoucherRedeemService();
	
	private final LocalDate today = LocalDate.of(2026, 12, 7);
	
	@Test
	void shouldAllowRedeem_OnExactExpiryDate() {
		boolean result = service.canApplyVoucher(VoucherStatus.ACTIVE, today, 100.0, today);
		assertTrue(result);
		}
	
	@Test
	void shouldAllowRedeem_WhenExpiryDateIsAfterToday() {
		LocalDate tomorow = today.plusDays(1);
		boolean result = service.canApplyVoucher(VoucherStatus.ACTIVE, tomorow, 150.0, today);
		assertTrue(result);
	}
	
	@Test
	void shouldAllowRedeem_WhenExpiryDateIsBeforeToday() {
		LocalDate yesterday = today.minusDays(1);
		boolean result = service.canApplyVoucher(VoucherStatus.ACTIVE, yesterday, 150.0, today);
		assertFalse(result);
	}
	
	@Test
	void shoulRejectRedeem_WhenStatusIsInvalidOrNull() {
		LocalDate futureDate = today.plusDays(1);
		assertFalse(service.canApplyVoucher(VoucherStatus.USED, futureDate, 150.0, today));
		assertFalse(service.canApplyVoucher(VoucherStatus.EXPIRED, futureDate, 150.0, today));
		assertFalse(service.canApplyVoucher(null, futureDate, 150.0, today));
	}
	
	@Test
	void shouldUseVietnamTimezoneByDefault() {
		assertEquals(ZoneId.of("Asia/Ho_Chi_Minh"), VoucherRedeemService.DEFAULT_ZONE);
	}
	
}
