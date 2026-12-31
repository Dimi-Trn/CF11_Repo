package gr.aueb.cf.ex;

import java.util.Scanner;

public class Εx2_1 {
    static void main(String[] args) {
        //Όλες τις μεθόδους τις αρχικοποιούμε με new
        //κλάση  μεταβλητή
        Scanner scanner = new Scanner(System.in);
        // System in is the keyboard
        int fahrenheit = 0;
        int celsius = 0;

        //num1 = scanner.nextInt - διαβαζει τον επομενο ακεραιο που δινει ο χρήστης, αγνοει τα white spaces

        System.out.println("Εισάγετε την θερμοκρασία φαρεναητ");
        fahrenheit = scanner.nextInt();
        celsius = (int) ((5.0/9)*(fahrenheit - 32));


        System.out.printf("Η θερμοκρασία φωματίου είναι %d βαθμοί κελσίου και %d βαθμοί φάρεναητ\n", celsius, fahrenheit);



    }

}
