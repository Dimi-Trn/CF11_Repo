package gr.aueb.cf.ex;


import java.util.Scanner;

/**
 * Σε ενα χωρο σταθμευσης η ώρα κοστίζει 2 ευρώ (200λεπτά)
 * και κάθε επιπλέον ώρα κοστίζει 1,5 ευρώ (150λεπτά)
 *
 * Ο χρήστης εισάγει τον αριθμό ωρών που σταθμευσε και το πρόγραμμα επιστρέφει το συνολικό κόστος
 *
 * Έστω ότι ο χρήστης εισάγει 6 ώρες το συνολικό κόστος είναι 9 ευρώ και 50 λεπτά
 *
 * (input - 1) * 150cents
 */

public class ParkingApp {

    public static void main(String[] args) {

        //Δήλωση και αρχικοποίηση μεταβλητών
        Scanner in  = new Scanner(System.in);
        int inputHours = 0;
        int euros = 0;
        int cent = 0;
        int totalCostInCents = 0;
        final int FIRST_HOUR_COST = 200;
        final int EACH_ADDITIONAL_HOUR_COST = 150;
        final int CENTS_PER_EURO = 100;

        //Data input
        System.out.println("Εισάγετε ώρες στάθμευσης");
        inputHours = in.nextInt();

        //Process
        totalCostInCents = FIRST_HOUR_COST + (inputHours - 1) * EACH_ADDITIONAL_HOUR_COST;
        euros = totalCostInCents / CENTS_PER_EURO;
        cent = totalCostInCents % CENTS_PER_EURO;

        //Εκτύπωση Αποτελεσμάτων
        System.out.printf("Συνολικό κόστος στάθμευσης: %d ευρώ και %d λεπτά\n", euros, cent);
    }
}
