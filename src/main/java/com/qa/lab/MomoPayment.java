package com.qa.lab;

public class MomoPayment implements PaymentMethod {
    @Override
    public String pay(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Số tiền phải lớn hơn 0");
        }
        return "MOMO:" + amount;
    }
}