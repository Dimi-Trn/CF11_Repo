package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * O χρήστης εισάγει έναν ακέραιο έστω n και το πρόγραμμα
 * υπολογίζει το γινόμενο 1 * 2 * 3.... * n
 */

public class PositivesCountApp {

    public static void main(String[] args) {


//        int num = 0;
//        int positivesCount = 0;
//
//
//        //Data input
//        System.out.print("Eισάγετε έναν ακέραιο (αρνητικός για έξοδο)\n");
//        num = sc.nextInt();
//
//
//        //Process
//        while(num >= 0) {
//            positivesCount++;
//            System.out.printf("Eισάγετε έναν ακέραιο (αρνητικός για έξοδο)\n");
//            num = sc.nextInt();
//        }
//
//        // Εκτυπωση
//        System.out.printf("Το πλήθος των θετικών είναι: %d", positivesCount);


        Scanner sc = new Scanner(System.in);

        int num;
        int positivesCount = 0;

        while (true) {
            System.out.println("Eισάγετε έναν ακέραιο (αρνητικός για έξοδο)");
            num = sc.nextInt();
            if (num < 0) {
                break;
            }
            if (num > 0) {
                positivesCount++;
            }
        }

        System.out.printf("Το πλήθος των θετικών είναι: %d%n", positivesCount);

    }
}