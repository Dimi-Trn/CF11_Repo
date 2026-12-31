package gr.aueb.cf.ch3;

import java.util.Scanner;

public class SecretApp {

    static void main(String[] args) {
        final int SECRET = 12;

        Scanner sc = new Scanner(System.in);
        int guess = 0;

        System.out.println("Try to guess the secret number");
        guess = sc.nextInt();

        if (guess == SECRET) {
            System.out.println("You guessed the secret number");
        } else {
            System.out.println("Wrong choice");
        }
    }
}
