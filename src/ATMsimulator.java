import java.util.Scanner;

public class ATMsimulator {
    double fixedAmount = 12500;
    double deposit(double amount)
    {
        amount =checkBalance(fixedAmount)+amount;
        return amount;
    }
    void Display(){
        System.out.println("choose any of the following options:\n");
        System.out.println("Check Balance, press-> 1\nDeposit Balance, press -> 2\nWithdraw Balance, press ->3" +
                "\nExit, press -> 4");
    }
    double Withdraw(double amount)
    {
        amount = checkBalance(fixedAmount)-amount;
        return amount;
    }
    double checkBalance(double Balance)
    {
        return Balance;
    }
    public static void main(String[] s) {
        ATMsimulator ATMS = new ATMsimulator();
        System.out.println("\t\t\t\t\t\t\t\t\t\tWELCOME ! to the ATM simulator");
        System.out.println("\t\t\t\t\t\t\t\t\t\t-------------------------------");
        System.out.print("Enter your Account Number : ");
        Scanner sc = new Scanner(System.in);
        String accnum = sc.nextLine();
        if (accnum.equals("2203410100033")) {
            System.out.println("Account Holder: Neetesh Bhardwaj");
        } else {
            System.out.println("you are not a customer, please contact branch for further details");
        }
       // System.out.println("for Withdraw, press -> 1\t for Deposit -> Press 2");
        ATMS.Display();
        String value = sc.next();
        if(value.equals("1"))
        {
            System.out.println("Your Current balance is: "+ATMS.checkBalance(ATMS.fixedAmount));
            ATMS.Display();
        }
        else if ( value.equals("2"))
        {
            System.out.print("Enter the amount to be deposit: ");
            double amount = sc.nextDouble();
            System.out.println("Your amount has been Deposited successfully, your current balance is: "+ATMS.deposit(amount));
            ATMS.Display();
        }
        else if ( value.equals("3"))
        {
            System.out.print("Enter the amount to withdraw: ");
            double amount = sc.nextDouble();
            System.out.println("your money has been deducted successfully, your current balance is: "+ATMS.Withdraw(amount));
            ATMS.Display();
        }
        else
            System.out.println("\t\t\tThank You, ! Keep Visited");

    }
}
