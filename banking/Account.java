package banking;

import java.util.ArrayList;
import java.util.List;

public class Account {
  private String accountNumber;
  private String holderName;
  private double balance;

  List<String> transactions = new ArrayList<>();

  public Account(String accountNumber, String holderName, double initialDeposit) {
    this.accountNumber = accountNumber;
    this.holderName = holderName;
    this.balance = initialDeposit;

    transactions.add("Account opened with initial deposit: " + initialDeposit);
  }

  public void deposit(double amount) {
    if(amount > 0) {
      balance += amount;
      transactions.add("Deposited: + " + amount + " | Balance: " + balance);
      System.out.println("Deposited amount: " + amount + ". New balance:: " + balance);
    }
    else {
      System.out.println("Invalid Amount!!");
    }
  }

  public void withdraw(double amount) {
    if(amount <= balance && amount > 0) {
      balance -= amount;
      transactions.add("Withdrawn: -₹" + amount + " | Balance: ₹" + balance);
      System.out.println("Withdraw amount: ₹" + amount + "New balance:: ₹" + balance);
    }
    else if(amount >= balance) {
      System.out.println("Your account balance is: ₹" + balance + ". Enter amount between them.");
    }
    else {
      System.out.println("Enter correct input!!!");
    }
    
  }

  public void printStatement() {
    System.out.println("\n--- Mini-Statement for " + holderName + " (" + accountNumber + ") ---");
    for (String record : transactions) {
      System.out.println("=>" + record);
    }
    System.out.println("Current Balance: " + balance);
  } 

  public String getHolderName() {
    return holderName;
  }

  public double getBalance() {
    return balance;
  }

  public String getAccountNumber() {
    return accountNumber;
  }

 
}

