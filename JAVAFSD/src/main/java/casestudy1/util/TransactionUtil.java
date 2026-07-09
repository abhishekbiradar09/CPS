package casestudy1.util;

public class TransactionUtil {

    public static double calculateInterest(double balance){
        return balance*0.05;
    }
    public static boolean isValidAmount(double amount){
       return amount>0;
    }

}