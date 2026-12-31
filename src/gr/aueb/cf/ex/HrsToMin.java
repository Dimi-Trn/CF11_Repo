package gr.aueb.cf.ex;

import java.util.Scanner;

public class HrsToMin {
    public static void main(String[] args) {

        //Αρχικοποίηση μεταβλητών
        int hrs = 0;
        int minutes = 0;
        int seconds = 0;
        final int Minutes_Per_Hour = 60;
        final int Seconds_Per_Minute = 60;

        //Data input
        Scanner sc = new Scanner(System.in);
        System.out.println("Εισάγετε σε ώρες εναν ακέραιο και θα τον μετατρέψω σε λεπτά");

        //Calculation
        hrs = sc.nextInt();
        minutes = hrs * Minutes_Per_Hour;
        seconds =  minutes * Seconds_Per_Minute;

        //Print
        System.out.printf("Το αποτέλεσμα εδω είναι %d λεπτά και %d δευτερόλεπτα\n", minutes, seconds);

    }
}
