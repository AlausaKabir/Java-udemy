package oop.bank;

//
public class SavingsAccount extends BankAccount {


    public SavingsAccount(String accountHolder, double balance) {
        super(accountHolder, balance);
    }

    public void withdraw(double amount){
        if (amount <= getBalance()){
            System.out.println("Withdrawing $" + amount + " from savings account.");
        } else {
            System.out.println("Insufficient funds to withdraw.");
        }
    }
}
