package gr.aueb.cf.ch5;

import java.util.Scanner;

/**
 * Ορίζει τις μεθόδους isEven και isOdd για
 * τον έλεγχο ενός ακεραίου αν είναι άρτιος
 * ή περιττός
 */
public class EvenOrOddApp {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int num1 = 0;
        boolean even = false;
        boolean odd = false;

        // Data input
        System.out.println("Εισάγετε έναν ακέραιο");
        num1 = in.nextInt();

        // Delegation - Call the services
        even = isEven(num1);
        odd = isOdd(num1);

        // Εκτύπωση
        System.out.println("Ο " + num1 + " είναι άρτιος: " + even);
        System.out.println("Ο " + num1 + " είναι περιττός: " + odd);
    }

    /**
     * Επιστρέφει true αν το a είναι άρτιος, false σε άλλη περίπτωση
     *
     * @param a the int to evaluate
     * @return  true if a is even, false otherwise
     */
    public static boolean isEven(int a) {
        return a % 2 == 0;
    }

    /**
     * Επιστρέφει true αν το a είναι περιττός, false σε άλλη περίπτωση
     *
     * @param a the int to evaluate
     * @return  true if a is odd, false otherwise
     */
    public static boolean isOdd(int a) {
        return !isEven(a);
    }
}