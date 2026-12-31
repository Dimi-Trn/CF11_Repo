package gr.aueb.cf.ch3;

import java.util.Scanner;

public class SecretIterative {

    static void main(String[] args) {
        final int SECRET = 12;

        Scanner sc = new Scanner(System.in);
        int guess = 0;



        while (true) {
            System.out.println("Try to guess the secret number between 1 and 12");
            guess = sc.nextInt();

            if (guess != SECRET) {
                System.out.println("Wrong guess, try again");
                continue; //re-enter the while loop
            }

            System.out.println("You guessed the secret number"); //since this is the only logical path after the first conditional, omit the else statement
            break;

//        if (guess == SECRET) {
//            System.out.println("You guessed the secret number");
//            break;
//        }
//
//        System.out.println("Wrong guess");

        }
    }
}
