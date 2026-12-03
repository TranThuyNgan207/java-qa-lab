package com.qa.lab;

public class CardPayment implements PaymentMethod {
    @Override
    public String pay(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Số tiền phải lớn hơn 0");
        }
        return "CARD:" + amount;
    }
}