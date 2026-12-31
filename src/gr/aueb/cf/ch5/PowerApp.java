package gr.aueb.cf.ch5;

import java.util.Scanner;

/**
 * Υπολογίζει την δύναμη του base^power με μέθοδο
 */
public class PowerApp {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int base = 0;
        int power = 0;
        int result = 0;

        // Data input
        System.out.println("Εισάγετε μια βάση και δύναμη");
        base = in.nextInt();
        power = in.nextInt();

        // Delegation - Call the service
        result = powerOfBase(base, power);

        // Εκτύπωση
        System.out.println("Το αποτέλεσμα του " + base + "^" + power + " είναι: " + result);
    }

    /**
     * Calculates a^b
     *
     * @param a the base
     * @param b the exponent
     * @return the result of a^b.
     *
     * here base = a & power = b κατά την κλήση της μεθόδου
     *
     */


    public static int powerOfBase(int a, int b) {

        int result = 1;

        for (int i = 1; i <= b; i++) {
            result *= a;
        }
        return result;
    }
}