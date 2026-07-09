package casestudy1.service;

public interface BankOperation  {
    void deposit(double amount);
    void deposit(int accNo,double amount);
    void withdraw(double amount);
    void withdraw(int accNo,double amount);
    void checkBalance();
    void checkBalance(int accNo);

}
