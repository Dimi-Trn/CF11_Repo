package gr.aueb.cf.ch5;

import java.util.Scanner;

/**
 * Εισάγουμε τις τρείς πλευρές του τριφώνου
 * και το πρόγραμμα αποφασίζει αν το τρίγωνο είναι ορθογώνιο
 *
 */


public class RightTriangle {

    public static void main(String[] args) {

        final double EPSILON = 0.000005;
        Scanner input = new Scanner(System.in);
        double a = 0;
        double b = 0;
        double c = 0;
        boolean isRight = false;

        System.out.println("Enter three sides of a triangle" +
                " (starting from the hypotinusa)");

        a = input.nextDouble();
        b = input.nextDouble();
        c = input.nextDouble();

        isRight = Math.abs(a * a - b * b - c * c) <= EPSILON; // συνθήκη που θα μπορούσε να ισχύει λογω περιορισμού ακριβείας του α^2 = β^2 + γ^2 που δεν βγαινει λογω double

        System.out.println("To τρίγωνο είναι ορθογώνιο: " + isRight);

    }

}
