package gr.aueb.cf.ex;

import java.util.Scanner;

public class Εx2_2 {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // System in is the keyboard
        int day = 0;
        int month = 0;
        int year = 0;


        System.out.println("Εισάγετε μια τυχαία ημερομηνία");
        System.out.print("Ημέρα: ");
        day = scanner.nextInt();

        System.out.print("Μήνας: ");
        month = scanner.nextInt();

        System.out.print("Έτος: ");
        year = scanner.nextInt() % 100;



        System.out.printf("Η ημερομηνία είναι %d / %d / %d\n", day, month, year);



    }

}
