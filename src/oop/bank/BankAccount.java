package oop.bank;

//Abstraction
public class BankAccount {
    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double balance){
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public String getAccountHolder(){
        return accountHolder;
    }

    public double getBalance(){
        return balance;
    }

    //Inheritance
    public void deposit(double amount){
        if (amount > 0){
            balance += amount;
        } else {
            System.out.println("Are you normal????");
        }
    }

    //Polymorphism and abstraction
    public void withdraw(double amount) {

    }
}
