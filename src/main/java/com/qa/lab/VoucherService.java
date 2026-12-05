package com.qa.lab;

import java.text.Normalizer;
import java.util.Objects;

public class VoucherService {
	public String applyVoucher(String voucherCode, String userTier) {
		if(voucherCode!= null) {
		 voucherCode = voucherCode.trim();
		}
		
		if("QA".equalsIgnoreCase(voucherCode) || "TET2026".equalsIgnoreCase(voucherCode)) {
			return "DISCOUNT_50";
		}
		
		if ("VIP".equals(userTier)) {
			return "DISCOUNT_20";
		}
		
		return "NO_DISCOUNT";
		
	}
	public boolean isSameVietnameseText(String text1, String text2) {
        if (text1 == null || text2 == null) {
            return Objects.equals(text1, text2);
        }
        String clean1 = Normalizer.normalize(text1, Normalizer.Form.NFC);
        String clean2 = Normalizer.normalize(text2, Normalizer.Form.NFC);
        return clean1.equals(clean2);
	}
}
