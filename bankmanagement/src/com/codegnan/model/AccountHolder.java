package com.codegnan.model;

public class AccountHolder {
    private int accountNumber;
    private String accountHolder;
    private double balance;

    public AccountHolder() {
        super();
    }

    public AccountHolder(int accountNumber, String accountHolder, double balance) {
        super();
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "AccountHolder [accountNumber=" + accountNumber + ", accountHolder=" + accountHolder + ", balance="
                + balance + "]";
    }
}
