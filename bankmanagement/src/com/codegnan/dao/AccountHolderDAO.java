package com.codegnan.dao;

import java.util.List;

import com.codegnan.exception.AccountDetailsNotFound;
import com.codegnan.exception.EnterValidAmountException;
import com.codegnan.exception.InsufficientFundsException;
import com.codegnan.model.AccountHolder;

public interface AccountHolderDAO {
    void save(AccountHolder account);
    List<AccountHolder> findAll();
    AccountHolder findBy(int accountNumber) throws AccountDetailsNotFound;
    double deposit(double amount, int accountNumber) throws EnterValidAmountException, AccountDetailsNotFound;
    double withdraw(double amount, int accountNumber) throws InsufficientFundsException, AccountDetailsNotFound;
    double checkBalance(int accountNumber) throws AccountDetailsNotFound;
    void showDetails(int accountNumber) throws AccountDetailsNotFound;
}
