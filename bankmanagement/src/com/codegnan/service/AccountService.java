package com.codegnan.service;

import java.util.List;

import com.codegnan.exception.AccountDetailsNotFound;
import com.codegnan.exception.EnterValidAmountException;
import com.codegnan.exception.InsufficientFundsException;
import com.codegnan.model.AccountHolder;

public interface AccountService {
    void addAccount(AccountHolder account);
    List<AccountHolder> getAllAccountHolder();
    AccountHolder getAccountByNumber(int accountNumber) throws AccountDetailsNotFound;
    double deposit(int accountNumber, double amount) throws EnterValidAmountException, AccountDetailsNotFound;
    double withdraw(int accountNumber, double amount) throws InsufficientFundsException, AccountDetailsNotFound;
    double getBalance(int accountNumber) throws AccountDetailsNotFound;
    void showDetails(int accountNumber) throws AccountDetailsNotFound;
}
