package com.qa.lab;

public interface PaymentGateway {
    boolean charge(double amount);
}