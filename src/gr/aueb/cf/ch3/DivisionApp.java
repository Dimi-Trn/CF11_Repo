package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει αριθμητή και παρονομαστή για να εκτελέσει διαίρεση.
 * Αν ο παρονομαστής είναι μηδεν δεν μπορει να εκτελεστεί και ο
 * χρήστης παιρνει κατάλληλο μήνυμα και ξαναπροσπαθεί. Αν ο αριθμητής είναι
 * μηδέν τότε σημαίνει έξοδος
 *
 */

public class DivisionApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numerator = 0;
        int denominator = 0;
        int result = 0;

        while (true) {

            System.out.print("Enter numerator: ");
            numerator = sc.nextInt();

            if (numerator == 0) {
                System.out.print("Exit Programm\n");
                break;
            }


            do {  //catch the process midway to ask only for denominator if true
                System.out.print("Enter denominator: \n");
                denominator = sc.nextInt();

                if (denominator == 0) {
                    System.out.print("Denominator cannot be zero. Try again");
                    continue;
                }
            } while (denominator == 0);


            result = numerator / denominator;
            System.out.print("Result: " + result);
            break;
        }


    }
}