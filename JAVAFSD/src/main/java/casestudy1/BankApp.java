package casestudy1;

import casestudy1.model.Account;
import casestudy1.service.BankService;
import casestudy1.util.TransactionUtil;

public class BankApp {
    static {
        System.out.println("Bank Application started");
    }

    public static void main(String[] args) {

        BankService service=new BankService();
        Account a1=new Account(101,"ram",1000);
        Account a2=new Account(102,"shyam",2000);

        service.addAccount(a1);
        service.addAccount(a2);
        service.displayAccounts();

        double amount=500;
        if(TransactionUtil.isValidAmount(amount)){
            service.deposit(102,amount);
        }
        service.checkBalance(102);
    }
}
