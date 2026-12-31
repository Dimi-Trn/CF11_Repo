package gr.aueb.cf.ch3;


import java.util.Scanner;

/**
 * Υπολογίζει το παραγιντικό του nl = 1 * 2 * 3 * .... * n
 * όπου το n είναι ακέραιος και το εισάγει ο χρήστης
 */

public class FactorialApp {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int input = 0;
        int factorial = 1;
        int i = 1;

        System.out.print("Enter an integer number: ");
        input = in.nextInt();


        while (i <= input) {
            factorial *= i;        //factorial = factorial * i
            i++;

        }
        System.out.printf("factorial: %d\nuser input: %d", factorial, input);
    }
}
