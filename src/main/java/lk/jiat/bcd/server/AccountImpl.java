package lk.jiat.bcd.server;

import BankingApp.AccountPOA;
import BankingApp.InsufficientBalance;

import java.util.HashMap;

public class AccountImpl extends AccountPOA {

    private HashMap<String, Double>db = new HashMap<>();

    @Override
    public double getBalance(String accNo) {
        return 0;
    }

    @Override
    public void deposit(String accNo, double amount) {

    }

    @Override
    public void withdraw(String accNo, double amount) throws InsufficientBalance {

    }
}
