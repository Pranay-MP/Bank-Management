package com.codegnan.dao;

import java.util.ArrayList;
import java.util.List;

import com.codegnan.exception.AccountDetailsNotFound;
import com.codegnan.exception.EnterValidAmountException;
import com.codegnan.exception.InsufficientFundsException;
import com.codegnan.model.AccountHolder;

public class AccountHolderDAOImple implements AccountHolderDAO {

    private List<AccountHolder> accountList = new ArrayList<>();

    @Override
    public void save(AccountHolder account) {
        accountList.add(account);
    }

    @Override
    public List<AccountHolder> findAll() {
        return accountList;
    }

    @Override
    public AccountHolder findBy(int accountNumber) throws AccountDetailsNotFound {
        for (AccountHolder e : accountList) {
            if (e.getAccountNumber() == accountNumber) {
                return e;
            }
        }
        throw new AccountDetailsNotFound("Account Number: " + accountNumber + " invalid");
    }

    @Override
    public double deposit(double amount, int accountNumber) throws EnterValidAmountException, AccountDetailsNotFound {
        if (amount <= 0) {
            throw new EnterValidAmountException("Amount must be greater than zero");
        }
        // require multiples of 100 (based on your original intent)
        if (amount % 100 != 0) {
            throw new EnterValidAmountException("Valid amount invalid (should be multiples of 100 like 100,200,500)");
        }

        AccountHolder a = findBy(accountNumber);
        double newBalance = a.getBalance() + amount;
        a.setBalance(newBalance);
        return newBalance;
    }

    @Override
    public double withdraw(double amount, int accountNumber) throws InsufficientFundsException, AccountDetailsNotFound {
        if (amount <= 0) {
            throw new InsufficientFundsException("Withdrawal amount must be greater than zero");
        }
        if (amount % 100 != 0) {
            throw new InsufficientFundsException("Withdrawal amount must be in multiples of 100");
        }

        AccountHolder a = findBy(accountNumber);
        double currentBalance = a.getBalance();
        if (currentBalance < amount) {
            throw new InsufficientFundsException("Insufficient Funds");
        }
        double newBalance = currentBalance - amount;
        a.setBalance(newBalance);
        return newBalance;
    }

    @Override
    public double checkBalance(int accountNumber) throws AccountDetailsNotFound {
        AccountHolder a = findBy(accountNumber);
        return a.getBalance();
    }

    @Override
    public void showDetails(int accountNumber) throws AccountDetailsNotFound {
        AccountHolder a = findBy(accountNumber);
        System.out.println("----BANK ACCOUNT DETAILS----");
        System.out.println("Account Number: " + a.getAccountNumber());
        System.out.println("Account Holder Name: " + a.getAccountHolder());
        System.out.println("Balance: " + a.getBalance());
    }
}
