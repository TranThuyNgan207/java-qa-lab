package com.qa.lab;

public class MomoGateway implements PaymentGateway {
    @Override
    public boolean charge(double amount) {
        System.out.println("Dang ket noi server Momo that...");
        return amount > 0 && amount <= 5000;
    }
}