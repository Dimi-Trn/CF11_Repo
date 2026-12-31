package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει έναν ακέραιο. Το πρόγραμμα
 * υπολογίζει το απόλυτο του ακεραίου. Το απόλυτο
 * ενός ακεραίου είναι πάντα θετικός.
 *
 * Για παράδειγμα, το απόλυτο του -5 είναι 5, ενώ
 * το απόλυτο του 5 είναι 5.
 */
public class AbsApp {

    public static void main(String[] args) {

        int num1 = 0;
        int abs = 0;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: \n");
        num1 = sc.nextInt();

        abs = (num1 >=0) ? num1 : -num1;

        System.out.printf("Το απόλυτο του %d είναι %d%n", num1, abs);

    }
}