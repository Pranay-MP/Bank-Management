package com.codegnan.service;

import java.util.List;

import com.codegnan.dao.AccountHolderDAO;
import com.codegnan.dao.AccountHolderDAOImple;
import com.codegnan.exception.AccountDetailsNotFound;
import com.codegnan.exception.EnterValidAmountException;
import com.codegnan.exception.InsufficientFundsException;
import com.codegnan.model.AccountHolder;

public class AccountServiceImple implements AccountService {

    private AccountHolderDAO dao = new AccountHolderDAOImple();

    @Override
    //save all accountHolder in list
    public void addAccount(AccountHolder account) {
        dao.save(account);
    }

    @Override
    //method for get all account holders
    public List<AccountHolder> getAllAccountHolder() {
        return dao.findAll();
    }

    @Override
    //find specific accountHolder by using aacountNumber
    public AccountHolder getAccountByNumber(int accountNumber) throws AccountDetailsNotFound {
        return dao.findBy(accountNumber);
    }

    @Override
    //return the amount after deposit
    public double deposit(int accountNumber, double amount) throws EnterValidAmountException, AccountDetailsNotFound {
        return dao.deposit(amount, accountNumber);
    }

    @Override
    //return the amount after withdraw
    public double withdraw(int accountNumber, double amount)
            throws InsufficientFundsException, AccountDetailsNotFound {
        return dao.withdraw(amount, accountNumber);
    }

    @Override
    //the balance
    public double getBalance(int accountNumber) throws AccountDetailsNotFound {
        return dao.checkBalance(accountNumber);
    }

    @Override
    //print all details
    public void showDetails(int accountNumber) throws AccountDetailsNotFound {
        dao.showDetails(accountNumber);
    }
}
