package com.qa.lab;

import java.util.Objects;

public class Account {
    private String ownerName;
    private String email;
    private double balance;
    private String pin;

    public Account(String ownerName, String email, double balance, String pin) {
        if (ownerName == null || ownerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Owner name must not be blank");
        }
        if (email == null || email.trim().isEmpty() || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email");
        }
        if (balance < 0) {
            throw new IllegalArgumentException("Balance must not be negative");
        }
        this.ownerName = ownerName.trim();
        this.email = email.trim();
        this.balance = balance;
        this.pin = pin;
    }

    public String getEmail() {
        return email;
    }

    public double getBalance() {
        return balance;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Account other = (Account) o;
        return Objects.equals(this.email, other.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.email);
    }

    @Override
    public String toString() {
        return "Account{ownerName='" + ownerName + "', email='" + email + "', balance=" + balance + "}";
    }
}