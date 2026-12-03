package com.qa.lab;

public class PaymentAudit {
    public String record(PaymentMethod method) {
        return "AUDIT_INTERFACE";
    }

    public String record(MomoPayment momo) {
        return "AUDIT_MOMO";
    }
}