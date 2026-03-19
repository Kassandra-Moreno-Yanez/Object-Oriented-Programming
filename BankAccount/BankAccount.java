package BankAccount;

import java.util.*;

public class BankAccount {
    Scanner sc = new Scanner(System.in);

    public void displayMenu() {
        System.out.println("Welcome to the Bank Account Management System!");
        System.out.println("Please select an option:");
        System.out.println("1. View Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. View Transaction History");
        System.out.println("5. Exit");
    }

}
