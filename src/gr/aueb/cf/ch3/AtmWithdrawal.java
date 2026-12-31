package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει ένα ποσό για ανάληψη (πολλαπλάσιο του 20).
 * Το πρόγραμμα αφαιρεί το ποσό από το υπόλοιπο του λογαριασμού ελέγχοντας:
 * 1) όταν το ποσό είναι 0, έξοδος
 * 2) όταν είναι αρνητικό, δεν επιτρέπεται ανάληψη
 * 3) όταν δεν είναι πολλαπλάσιο του 20, δεν επιτρέπεται ανάληψη
 * 4) όταν υπερβαίνει το υπόλοιπο, δεν επιτρέπεται ανάληψη
 */
public class AtmWithdrawal {

    public static void main(String[] args) {
        final int EXIT = 0;
        final int EURO20 = 20;
        Scanner sc = new Scanner(System.in);
        int balance = 500;
        int amount;

        while (true) {
            System.out.printf("Εισάγετε ποσό ανάληψης (πολλαπλάσιο του %d, %d για έξοδο): ", EURO20, EXIT);
            amount = sc.nextInt();

            if (amount == EXIT) {
                System.out.println("Επιλέξατε έξοδο...");
                break;
            }

            if (amount < 0) {
                System.out.println("Το ποσό πρέπει να είναι θετικό");
                continue;
            }

            if (amount % EURO20 != 0) {
                System.out.println("Το ποσό πρέπει να είναι πολλαπλάσιο του " + EURO20);
                continue;
            }

            if (amount > balance) {
                System.out.println("Ανεπαρκές υπόλοιπο");
                continue;
            }

            balance -= amount;
            System.out.printf("Ανάληψη %d ευρώ (%d χαρτονομίσματα των %d)%n",
                    amount, amount / EURO20, EURO20);
        }

        System.out.printf("Το υπόλοιπο είναι %d ευρώ%n", balance);
    }
}