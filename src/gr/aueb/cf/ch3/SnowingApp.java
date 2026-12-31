package gr.aueb.cf.ch3;
/**
 * O χρήστης εισάγει αν βρέχει και τη θερμοκρασία και το
 * πρόγραμμα αποφασίζει αν χιονίζει. Χιονίζει σημαίνει ότι βρέχει
 * και η θερμοκρασία είανι κάτω απο το μηδέν
 */


import java.util.Scanner;

public class SnowingApp {

    //Αρχικοποίηση μεταβλητών
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        boolean isRaining = false;
        int temperature = 0;
        boolean isSnowing = false;

        System.out.println("Εισάγετε αν βρέχει (true/false)");
        isRaining = in.nextBoolean();


        System.out.println("Εισάγετε την θερμοκρασία");
        temperature = in.nextInt();

        isSnowing = isRaining && (temperature < 0);

        System.out.printf("Ε και τελικά χιονίζει? %b\n",isSnowing);


    }

}
