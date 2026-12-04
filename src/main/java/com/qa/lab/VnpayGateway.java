package com.qa.lab;

public class VnpayGateway implements PaymentGateway {
    @Override
    public boolean charge(double amount) {
        System.out.println("Dang ket noi server VNPAY that...");
        return amount > 0;
    }
}