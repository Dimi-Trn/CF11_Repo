package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * O χρήστης εισάγει έναν ακέραιο έστω n και το πρόγραμμα
 * υπολογίζει το γινόμενο 1 * 2 * 3.... * n
 */

public class MuIApp {

    static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int num = 1;
        int result = 1;
        int i = 1;


        //Data input
        System.out.print("Eισάγετε έναν ακέραιο για να υπολογιστεί το γινόμενο του\n");
        num = in.nextInt();


        //Process
        while(i <= num) {
            result *= i;           //result = result * 1
            i++;
        }

        // Εκτυπωση
        System.out.printf("Το γινόμενο είναι: %d", result);

    }
}
