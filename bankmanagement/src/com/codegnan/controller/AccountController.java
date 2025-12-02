package com.codegnan.controller;

import java.util.List;

import com.codegnan.exception.AccountDetailsNotFound;
import com.codegnan.exception.EnterValidAmountException;
import com.codegnan.exception.InsufficientFundsException;
import com.codegnan.model.AccountHolder;
import com.codegnan.service.AccountService;
import com.codegnan.service.AccountServiceImple;

public class AccountController {
    public static void main(String[] args) {
        AccountService service = new AccountServiceImple();
        //add account holders
        service.addAccount(new AccountHolder(10122, "Pranay", 2000));
        service.addAccount(new AccountHolder(10123, "Vinay", 3000));
        service.addAccount(new AccountHolder(10124, "Durga", 4000));

        // print all account holders
        List<AccountHolder> allHolder = service.getAllAccountHolder();
        for (AccountHolder h : allHolder) {
            System.out.println(h);
        }

        // find one
        try {
            System.out.println("Account lookup: " + service.getAccountByNumber(10122));
        } catch (AccountDetailsNotFound e) {
            e.printStackTrace();
        }

        // deposit 
        try {
            double newBal = service.deposit(10122, 500); // 500 is not multiple of 100 -> EnterValidAmountException
            System.out.println("New balance after deposit: " + newBal);
        } catch (EnterValidAmountException | AccountDetailsNotFound ex) {
            System.out.println("Deposit failed: " + ex.getMessage());
        }

        // try deposit with multiple of 100
        try {
            double newBal = service.deposit(10122, 1000);
            System.out.println("New balance after deposit: " + newBal);
        } catch (EnterValidAmountException | AccountDetailsNotFound ex) {
            System.out.println("Deposit failed: " + ex.getMessage());
        }

        // withdraw example
        try {
            double newBal = service.withdraw(10122, 500);
            System.out.println("New balance after withdraw: " + newBal);
        } catch (InsufficientFundsException | AccountDetailsNotFound ex) {
            System.out.println("Withdraw failed: " + ex.getMessage());
        }

        // show details
        try {
            service.showDetails(10122);
        } catch (AccountDetailsNotFound e) {
            e.printStackTrace();
        }
    }
}
