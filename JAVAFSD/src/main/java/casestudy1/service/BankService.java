package casestudy1.service;

import casestudy1.model.Account;

public class BankService implements BankOperation {
    private static final double MIN_BALANCE = 500;

    private final Account[] accounts = new Account[5];
    private int count = 0;

    public void addAccount(Account acc) {
        if (count < accounts.length)
            accounts[count++] = acc;
        else
            System.out.println("Storage is full");
    }

    @Override
    public void deposit(double amount) {
        accounts[0].setBalance(accounts[0].getBalance() + amount);
    }

    @Override
    public void deposit(int accNo, double amount) {
        for (int i = 0; i < count; i++) {
            if (accounts[i].getAccNo() == accNo) {
                accounts[i].setBalance(accounts[i].getBalance() + amount);
                System.out.println("Amount deposited successfully");
            }
        }
    }

    @Override
    public void withdraw(double amount) {
        if (accounts[0].getBalance() >= amount)
            accounts[0].setBalance(accounts[0].getBalance() - amount);
    }

    @Override
    public void withdraw(int accNo, double amount) {
        for (int i = 0; i < count; i++) {
            if (accounts[i].getAccNo() == accNo) {
                if (accounts[i].getBalance() >= MIN_BALANCE) {
                    accounts[0].setBalance(accounts[i].getBalance() - amount);
                    System.out.println("Amount deposited successfully");
                } else {
                    System.out.println("Minimum balance has to be maintained");
                }

            }
        }
    }

    @Override
    public void checkBalance() {
        System.out.println("Balance " + accounts[0].getBalance());
    }

    @Override
    public void checkBalance(int accNo) {
        for (int i = 0; i < count; i++) {
            if (accounts[i].getAccNo() == accNo) {
                System.out.println("Balance " + accounts[i].getBalance() +" "+accounts[i].getName()+ " "+accounts[0].getBalance());
            }
        }

    }

    public void displayAccounts() {

        for (int i = 0; i < count; i++) {
            System.out.println(accounts[i].getAccNo() + "  " + accounts[i].getName() + " " + accounts[i].getBalance() + " ");
        }
    }

}
