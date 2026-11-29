
package banking;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

public class BankApp {
    public static void main(String[] args) {

        Map<String, Account> accounts = new HashMap<>();

        Scanner scanner = new Scanner(System.in);

        accounts.put("101", new Account("101", "Anil Kapoor", 5000.0));
        accounts.put("102", new Account("102", "Ranbir Kapoor", 25821100));
        accounts.put("103", new Account("103", "Amitabh Bachhan", 7000000.0));

        while (true) {
            try {
                System.out.println("\n=== MINI BANK SYSTEM ===");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit Money");
                System.out.println("3. Withdraw Money");
                System.out.println("4. Create New Account");
                System.out.println("5. Mini Statement");
                System.out.println("6. Exit");
                System.out.print("Choose an option: ");

                int choice = scanner.nextInt();

                if (choice < 1 || choice > 6) {
                    System.out.println("Please enter a number between 1-6");
                    continue;
                }

                if (choice == 6) {
                    System.out.println("Thank you for banking with us :)");
                    break;
                }

                // Create new account
                if (choice == 4) {

                    System.out.print("Enter a new account number: ");
                    String newAccountNumber = scanner.next();
                    scanner.nextLine();

                    if (accounts.containsKey(newAccountNumber)) {
                        System.out.println("Account number already exists!");
                        continue;
                    }

                    System.out.print("Enter account holder name: ");
                    String newAccountHolder = scanner.nextLine();

                    System.out.print("Enter deposited amount (Min: 500): ");
                    double minDeposit = scanner.nextDouble();

                    if (!Double.isFinite(minDeposit) || minDeposit < 500) {
                        System.out.println("Enter a valid deposit of at least 500!");
                        System.out.println(!Double.isFinite(minDeposit));
                        continue;
                    }

                    accounts.put(newAccountNumber,
                            new Account(newAccountNumber,
                                    newAccountHolder, minDeposit));

                    System.out.println("\nAccount created successfully!");
                    System.out.println("Account Number: " + newAccountNumber);
                    System.out.println("Account Holder: " + newAccountHolder);
                    System.out.println("Account Balance: " + minDeposit);

                    continue;
                }

                // Existing account operations
                System.out.print("Enter account number: ");
                String accNo = scanner.next();

                Account currentAccount = accounts.get(accNo);

                if (currentAccount == null) {
                    System.out.println("Account not found!");
                    continue;
                }

                if (choice == 1) {
                    System.out.println("Your balance is: "
                            + currentAccount.getBalance());
                }

                if (choice == 2) {
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = scanner.nextDouble();

                    currentAccount.deposit(depositAmount);
                }

                if (choice == 3) {
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = scanner.nextDouble();

                    currentAccount.withdraw(withdrawAmount);
                }

                if (choice == 5) {
                    currentAccount.printStatement();
                }

            } catch (InputMismatchException e) {

                System.out.println("Enter a valid input!");
                scanner.nextLine();
            }
        }

        scanner.close();
    }
}
