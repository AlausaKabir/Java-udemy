package oop.bank;

public class CheckingAccount extends BankAccount {
    public CheckingAccount(String accountHolder, double balance){
        super(accountHolder, balance);
    }

    public void withdraw(double amount){
        double overdraftLimit = 100;
        if (amount <= getBalance() + overdraftLimit){
            System.out.println("Withdrawing #" + amount + " from checking");
        } else {
            System.out.println("Reached limit of overdraft");
        }
    }
}
