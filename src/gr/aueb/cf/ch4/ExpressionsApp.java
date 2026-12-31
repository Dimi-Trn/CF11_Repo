package gr.aueb.cf.ch4;

/**
 * Demo για floating numbers
 */


public class ExpressionsApp {

    public static void main(String[] args) {

        final double PI = 3.14;
        int myInt = 10;
        float myFloat = 10.5f; //Type suffix ->typecast
        double myDouble = 10.5;
        double result = 0.0;

        result = myInt + myFloat + myDouble;  // auto - widening

        System.out.println("Result = " + result);
        System.out.printf("Formatted Result = % 2f\n", result);

        // Protimame double apo to na kanoume typecast se float


        System.out.printf("PI: % 5e", PI);

    }

}
