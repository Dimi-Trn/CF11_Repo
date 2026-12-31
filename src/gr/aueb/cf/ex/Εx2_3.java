package gr.aueb.cf.ex;

import java.util.Scanner;

public class Εx2_3 {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // System in is the keyboard
        int km = 0;
        int rideCost = 0;
        int rideCostEuro = 0;
        int rideCostCents = 0;


        System.out.println("Εισάγετε την απόσταση σε χιλιόμετρα");
        km = scanner.nextInt();

        rideCost = 374 * km;
        rideCostEuro = rideCost / 100;
        rideCostCents = rideCost % 100;


        System.out.printf("Η απόσταση είναι %d και το συνολικό κόστος διαδρομής είναι %d και %d λεπτά\n", km, rideCostEuro, rideCostCents );


    }

}
