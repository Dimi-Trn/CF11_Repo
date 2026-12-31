package gr.aueb.cf.ch3;
/**
 * O χρήστης εισάγει έναν ακέραιο που αναπαριστά
 * θερμοκρασία. Το πρόγραμμα αποφασίζει αν η
 * θερμοκρασία είναι < 0 ή όχι και αποθηκεύει το
 * αποτέλεσμα σε μια μεταβλητή boolean έστω isTempBelowZero
 */



import java.util.Scanner;

public class TemperatureApp {

    //Αρχικοποίηση μεταβλητών
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int temperature = 0;
        boolean isTempBelowZero = false;

        System.out.println("Εισάγετε την θερμοκρασία (ακέραια τιμή)");
        temperature = in.nextInt();

        isTempBelowZero = temperature < 0;

        System.out.println ("Η θερμοκρασία είναι κάτω από το μηδέν: " + isTempBelowZero);

    }

}
