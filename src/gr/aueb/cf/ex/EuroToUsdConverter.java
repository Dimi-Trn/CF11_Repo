package gr.aueb.cf.ex;

import java.util.Scanner;

/**
 * Ο χρήστης δίνει ακέραιο ποσό σε ευρώ και
 * το πρόγραμμα το μετατρέπει σε δολάρια ΗΠΑ με
 * βάση μια ισοτιμία. Έστω 1 ευρώ = 99 USA cents.
 *
 * Για παράδειγμα αν δώσει 100 ευρώ τότε
 * τα σθνολικά cents είναι 9900 και αυτό αντιστοιχεί
 * σε 99 USA Dollars και 0 USA cents.
 *
 */


public class EuroToUsdConverter {
    public static void main(String[] args) {

        //Δήλωση και αρχικοποίηση
        final int Parity = 99;
        final int CENTS_PER_DOLLAR = 100;

        Scanner in = new Scanner(System.in);
        int inputEuros = 0;
        int totalUsaCents = 0;
        int usaDollars = 0;
        int usaCents = 0;

        //
        System.out.println(" Eισάγετε το ποσό σε ευρώ");
        inputEuros = in.nextInt();


        //Processing
        totalUsaCents = inputEuros * Parity;
        usaDollars = totalUsaCents / CENTS_PER_DOLLAR;
        usaCents = totalUsaCents % CENTS_PER_DOLLAR;

        //Εκτύπωση
        System.out.printf("%d ευρώ = %d USA δολάρια και %d USA cents", inputEuros, usaDollars, usaCents);
    }
}
