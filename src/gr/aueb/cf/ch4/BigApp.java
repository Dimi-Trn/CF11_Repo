package gr.aueb.cf.ch4;

import java.math.BigInteger;
import java.util.Scanner;

/** Υπολογιζει το base^power για μεγάλους ακεραίους
 *
 *
 */



public class BigApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BigInteger base  = BigInteger.ZERO; // Η ζερο ερχεται απο την κλαση biginteger και αρχικοποιεί (εχει λειτουργικότητα) όπως κανουμε γενικά
        BigInteger power = BigInteger.ZERO;
        BigInteger result = BigInteger.ONE; // αρχικοποίηση στο 1 επειδή είναι γινόμενο

        System.out.println("Enter base and power: \n");
        base = sc.nextBigInteger();
        power = sc.nextBigInteger();

        for (int i = 1; i <= power.intValue(); i++) { //power.intValue() μετατρεπει τον power που ειναι Big Integer σε int
            result = result.multiply(base);
        }

        // Eκτύπωση αποτελεσμάτων
        System.out.printf("%d^%d = %d\n", base, power, result);
    }
}
