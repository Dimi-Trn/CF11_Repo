package gr.aueb.cf.ch5;

import java.util.Scanner;

/**
 * Υπολογίζει με την χρηση μεθόδου το παραγοτικο
 * του n! = 1 * 2 * .. * n
 */

public class Factorial {

    public static void main(String[] args) {

        Scanner in  = new Scanner(System.in);
        int n = 0;
        int result = 0;

        //Data input
        System.out.println("Eισάγετε έναν θετικό ακέραιο");
        n = in.nextInt();

        //Delegation - Call the service
        result = facto(n);

        //Εκτύπωση
        System.out.println("Το παραγοντικό του " + n + "είναι:" + result);
    }

    /**
     * calculates the factorial of n
     *
     * @param n     the number to calculate the factorial for
     * @return      the factorial of n.
     */


    public static int facto(int n) { //facto is the method name
        int result = 1;

        for (int i = 1; i <= n; i++) {
            result *= i;
        }

        return result;
    }

}
