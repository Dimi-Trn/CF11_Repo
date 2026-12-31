package gr.aueb.cf.ch1;


import java.util.Scanner;

/**
 * O χρήστης εισάγει 2 ακεραίους απο το stdin (keyboard)
 * υπολογιζει το αθροισμα και εκτυπώνει
 */


public class AddScannerApp {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // System in is the keyboard
        int num1 = 0;
        int num2 = 0;
        int sum = 0;

        //Input
        System.out.println("Εισάγετε δύο ακεραίους");
        num1 = scanner.nextInt();
        num2 = scanner.nextInt();

        sum = num1 + num2;


        System.out.printf("To άθροισμα των %d και %d είναι %d\n", num1, num2, sum);

    }
}
