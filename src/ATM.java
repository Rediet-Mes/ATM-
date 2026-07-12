import java.util.ArrayList;
import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to ATM machine");
        int password = 7890;
        int balance = 1000;
        int attempts = 3;
        ArrayList<String> transactions = new ArrayList<>();
        while (attempts > 0) {
            System.out.print("Enter your 4 digit Pin: ");
            int pin;
            try {
                pin = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter numbers only.");
                sc.next();
                continue;
            }
            if (pin == password) {
                System.out.println("Pin Accepted!");
                while (true) {
                    System.out.println(" ---ATM Menu---");
                    System.out.println(" 1. check balance");
                    System.out.println("2. Deposit Money");
                    System.out.println("3. Withdraw Money");
                    System.out.println("4. Mini Statement");
                    System.out.println("5. Exit");
                    System.out.println(" ------------------");
                    System.out.print("Enter your choice(1-5: ");
                    int choice;
                    try {
                        choice = sc.nextInt();
                    } catch (Exception e) {
                        System.out.println("Invalid input! Please enter a number");
                        sc.next();
                        continue;
                    }
                    if (choice == 1) {
                        System.out.println("Your current balance is ETB: " + balance);
                    } else if (choice == 2) {
                        System.out.println("Enter amount to deposit in ETB: ");
                        int deposit = sc.nextInt();
                        if (deposit <= 0) {
                            System.out.println("Amount must be greater than 0. ");
                        } else {
                            balance += deposit;
                            transactions.add("Deposited ETB" + deposit);
                            System.out.println("Deposited ETB" + ".New Balance:" + balance);
                        }
                    } else if (choice == 3) {
                        System.out.print("Enter amount to withdraw: ETB ");
                        int withdraw = sc.nextInt();
                        if (withdraw <= 0) {
                            System.out.println("Amount must be greater than 0");
                        } else {
                            balance -= withdraw;
                            transactions.add("Withdraw ETB" + withdraw);
                            System.out.println("Withdraw ETB " + withdraw + ".Remaining balance: ETB " + balance);
                        }
                    } else if (choice == 4) {
                        System.out.println("\n Mini statement: ");
                        if (transactions.isEmpty()) {
                            System.out.println("No recent transactions. ");
                        } else {
                            int start = Math.max(transactions.size() - 5, 0);
                            for (int i = start; i<transactions.size();
                            i++){
                                System.out.println("-" + transactions.get(i));
                            }
                        }
                        System.out.println("--------------------");
                    } else if (choice == 5) {
                        System.out.println("Thank you for using ATM. Please visit Again! ");
                        break;
                    } else {
                        System.out.println("Invalid choice. please enter between 1-5.");
                    }
                }
                break;
            } else {
                attempts--;
                System.out.println("Incorrect PIN " + attempts + "Attempt(s) left. ");
                if (attempts == 0) {
                    System.out.println("Too many incorrect attempts. card blocked.");
                }
            }
        }
        sc.close();
    }
}