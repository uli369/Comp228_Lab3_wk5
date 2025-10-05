package com.ua.week5;

import java.util.Scanner;

public class DriverMainClass_UlisesArcentales {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BankAccount_UA[] accounts = new BankAccount_UA[3];
        System.out.println("Create 3 accounts (B = BankAccount, S = SavingsAccount).");

        for (int i = 0; i < 3; i++) {
            System.out.print("Account " + (i + 1) + " type (B/S): ");
            String type = sc.nextLine().trim();

            System.out.print("Account " + (i + 1) + " number: ");
            String accNo = sc.nextLine().trim();

            System.out.print("Account " + (i + 1) + " initial balance: ");
            double initBal = readNonNegative(sc);

            if (type.equalsIgnoreCase("S")) {
                accounts[i] = new SavingsAccount_UA(accNo, initBal);
            } else {
                accounts[i] = new BankAccount_UA(accNo, initBal);
            }
        }

        System.out.println();
        System.out.println("Run 1");
        BankAccount_UA runAccount = new BankAccount_UA("R1-ACC", 1500);
        System.out.printf("Initial balance: $%.2f%n", runAccount.getBalance());
        runAccount.deposit(1000);
        System.out.printf("New balance after depositing $1000: $%.2f%n", runAccount.getBalance());

        System.out.println();
        System.out.println("Run 2");
        runAccount.withdraw(600);
        System.out.printf("New balance after withdrawing $600: $%.2f%n", runAccount.getBalance());

        System.out.println();
        System.out.println("Run 3");
        try {
            runAccount.withdraw(2500);
            System.out.printf("New balance after withdrawing $2500: $%.2f%n", runAccount.getBalance());
        } catch (IllegalArgumentException ex) {
            System.out.println("Withdrawal failed: " + ex.getMessage());
        }

        sc.close();
    }

    private static double readNonNegative(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                double v = Double.parseDouble(line);
                if (v >= 0) return v;
            } catch (NumberFormatException ignored) {
            }
            System.out.print("Enter a valid non-negative number: ");
        }
    }
}
