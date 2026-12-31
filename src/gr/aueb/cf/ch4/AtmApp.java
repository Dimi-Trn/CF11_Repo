package gr.aueb.cf.ch4;

import java.util.Scanner;

/**
 * Demo ενος Bank ATM. Εμφανίζουμε ενα μενού για ανάληψη
 * και κατάθεση και το πρόγραμμα υλοποιεί την επιλογή
 * και δίνει και feedback στον χρήστη.
 */


public class AtmApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int balance = 10000;
        int choice = 0;
        int amount = 0;


        while (true) {
            System.out.println("\n----ATM Menu---");
            System.out.println("1. Ανάληψη");
            System.out.println("2. Κατάθεση");
            System.out.println("3. Έξοδος");
            System.out.println("Επιλογή");

            choice = sc.nextInt();

            if (choice == 3) {
                System.out.println("Έξοδος...");
                break;
            }

            switch (choice) {
                case 1:
                    System.out.print("Εισάγετε ποσό ανάληψης\n");
                    amount = sc.nextInt();

                    if (amount <= 0) {
                        System.out.println("To ποσό πρέπει να είναι θετικό\n");
                        continue;
                    }

                    if (amount > balance) {
                        System.out.println("Ανεπαρκές υπόλοιπο\n");
                        continue;
                    }

                    balance -= amount; // balance = balance - amount;
                    System.out.println("Νέο υπόλοιπο:" + balance);
                    break;

                case 2:
                    System.out.print("Εισάγετε ποσό κατάθεσης");
                    amount = sc.nextInt();

                    if (amount <= 0) {
                        System.out.println("To ποσό πρέπει να είναι θετικό");
                        continue;
                    }

                    balance += amount; // balance = balance + amount;
                    System.out.println("Νέο υπόλοιπο:" + balance);
                    break;
                default: // βγαίνει απο την λούπα της continue;
                    System.out.println("Λάθος επιλογή");
                    break;
            }
        }

        System.out.println("Ευχαριστούμε που χρησιμοπιήσατε την εφαρμογή");
    }
}
