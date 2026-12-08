package com.qa.lab;

import java.time.LocalDate;
import java.time.ZoneId;

public class VoucherRedeemService {

    public static final ZoneId DEFAULT_ZONE = ZoneId.of("Asia/Ho_Chi_Minh");

    public boolean canApplyVoucher(VoucherStatus status, LocalDate expiryDate, double orderAmount) {
        return canApplyVoucher(status, expiryDate, orderAmount, LocalDate.now(DEFAULT_ZONE));
    }

    public boolean canApplyVoucher(VoucherStatus status, LocalDate expiryDate, double orderAmount, LocalDate today) {
        if (status == null || expiryDate == null || today == null) {
            return false;
        }
        return status == VoucherStatus.ACTIVE
                && !expiryDate.isBefore(today)
                && orderAmount >= 100.0;
    }
}