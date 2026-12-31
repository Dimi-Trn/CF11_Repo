package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * O χρήστης εισάγει την τιμή ενός προϊόντος
 * και το ποσοστό εκπτωσης και το πρόγραμμα υπολογίζει
 * την τελική τιμή
 */


public class DiscountApp {

    public static void main(String[] args) {
        int price = 0;
        int percentageDiscount = 0;
        int discountFinal = 0;

        Scanner sc = new Scanner(System.in);


        while (true) {
            System.out.print("Enter an product price: \n");
            price = sc.nextInt();


            if (price == 0) {
                System.out.print("Price cannot be zero \n");
                break;
            }

            if (price < 0) {
                System.out.print("Price cannot be negative \n");
                continue;
            }

            System.out.print("Enter its discount 0 to 100: \n");
            percentageDiscount = sc.nextInt();

            if (percentageDiscount < 0 || percentageDiscount > 100) {
                System.out.print("discount should be between 0 and 100: \n");
                continue;
            }

            discountFinal = price - (price * percentageDiscount)/100;
            System.out.printf("The product discounted price is: %d\n", discountFinal);
            break;
        }

        System.out.printf("Thank you for using our services\n");
    }
}