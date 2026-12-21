
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Bank bank = new Bank();

        System.out.println("================================");
        System.out.println("     WELCOME TO OPEYEMI BANK");
        System.out.println("================================");

        while (true) {

            System.out.println("\n1. Register Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Transfer");
            System.out.println("6. Exit");

            System.out.print("\nEnter your choice: ");

            if (!input.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                input.nextLine();
                continue;
            }

            int choice = input.nextInt();

            switch (choice) {

                case 1:
                    try {
                        System.out.print("Create your four-digit PIN: ");
                        String pin = input.next();

                        bank.registerAccount(pin);

                        System.out.println("Account created successfully!");

                    } catch (IllegalArgumentException e) {
                        System.out.println("Registration failed: " + e.getMessage());
                    }
                    break;

                case 2:
                    try {
                        System.out.print("Enter your PIN: ");
                        String depositPin = input.next();

                        System.out.print("Enter amount to deposit: ");
                        int depositAmount = input.nextInt();

                        bank.deposit(depositAmount, depositPin);

                        System.out.println("Deposit successful!");

                    } catch (IllegalArgumentException | SecurityException e) {
                        System.out.println("Deposit failed: " + e.getMessage());
                    } catch (java.util.InputMismatchException e) {
                        System.out.println("Please enter a valid amount.");
                        input.nextLine();
                    }
                    break;

                case 3:
                    try {
                        System.out.print("Enter your PIN: ");
                        String withdrawPin = input.next();

                        System.out.print("Enter amount to withdraw: ");
                        int withdrawAmount = input.nextInt();

                        if (bank.withdraw(withdrawAmount, withdrawPin)) {
                            System.out.println("Withdrawal successful!");
                        } else {
                            System.out.println("Withdrawal failed! Insufficient balance.");
                        }

                    } catch (IllegalArgumentException | SecurityException e) {
                        System.out.println("Withdrawal failed: " + e.getMessage());
                    } catch (java.util.InputMismatchException e) {
                        System.out.println("Please enter a valid amount.");
                        input.nextLine();
                    }
                    break;

                case 4:
                    System.out.print("Enter your PIN: ");
                    String balancePin = input.next();

                    try {
                        int balance = bank.getBalance(balancePin);

                        if (balance == -1) {
                            System.out.println("Account not found!");
                        } else {
                            System.out.println("Your account balance is: " + balance);
                        }

                    } catch (SecurityException e) {
                        System.out.println("Access denied: " + e.getMessage());
                    }
                    break;

                case 5:
                    try {
                        System.out.print("Enter sender's PIN: ");
                        String senderPin = input.next();

                        System.out.print("Enter receiver's PIN: ");
                        String receiverPin = input.next();

                        System.out.print("Enter amount to transfer: ");
                        int transferAmount = input.nextInt();

                        if (bank.transfer(transferAmount, senderPin, receiverPin)) {
                            System.out.println("Transfer successful!");
                        } else {
                            System.out.println(
                                    "Transfer failed! Check account details or balance."
                            );
                        }

                    } catch (IllegalArgumentException | SecurityException e) {
                        System.out.println("Transfer failed: " + e.getMessage());
                    } catch (java.util.InputMismatchException e) {
                        System.out.println("Please enter a valid amount.");
                        input.nextLine();
                    }
                    break;

                case 6:
                    System.out.println("\nThank you for banking with Opeyemi Bank!");
                    System.out.println("Have a wonderful day!");
                    input.close();
                    return;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}
