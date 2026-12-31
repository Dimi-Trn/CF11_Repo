package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Υπολογίζει το άθροισμα των ακεραίων απο το 1 εως το 10
 */

public class SumApp {

    static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int num = 1;
        int sum = 0;
        int i = 0;

        System.out.println("Εισάγετε έναν ακέραιο για να υπολογίσετε το άθροισμα");
        num = in.nextInt();

        while (i <= num) {
            sum += i;  // sum = sum + 1;
            i++;
        }

        System.out.println("Το άθροιμα είναι:" + sum);

    }
}
