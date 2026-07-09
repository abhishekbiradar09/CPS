package casestudy1.model;

public class SavingAccount extends Account{
    private static final double MIN_BALANCE=500;

    public SavingAccount(int accNo,String name, double balance){
        super(accNo,name,balance);
    }

    public void withdraw(double amount){
        if(getBalance()-amount>=MIN_BALANCE){

        }

    }

}
