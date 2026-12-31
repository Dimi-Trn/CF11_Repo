package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Tριαδικός τελεστής για τον υπολογισμό
 * του μικρότερου μεταξύ δύο ακεραίων
 *
 */


public class TernaryApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int min = 0;

        System.out.println("Εισάγεται 2 ακεραίους");
        num1 = sc.nextInt();
        num2 = sc.nextInt();


        min = (num1 < num2) ?  num1 : num2;  //αν ισχυει η συνθηκη εκχωρεί το num1 αλλιως αν δεν ισχυει εκχωρεί στο num2

        System.out.printf("Ο μικρότερος μεταξύ %d και %d είναι ο %d", num1, num2, min);

    }
}