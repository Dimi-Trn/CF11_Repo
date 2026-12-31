package gr.aueb.cf.ch3;

import java.util.Scanner;

public class GradesApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalMarks = 0;
        int modulesCount = 0;
        double average = 0.0;

        while (true) {
            System.out.println("Εισάγετε το άθροισμα των βαθμών (-1 για έξοδο)");
            totalMarks = sc.nextInt();

            if (totalMarks == -1) {
                System.out.println("Επιλέξατε έξοδο...");
                break;
            }

            if (totalMarks < 0) {
                System.out.println("Το άθροισμα των βαθμών πρέπει να είναι θετικός.");
                continue;
            }

            System.out.println("Εισάγετε το πλήθος των μαθημάτων");
            modulesCount = sc.nextInt();

            if (modulesCount <= 0) {
                System.out.println("Το πλήθος των μαθημάτων πρέπει να είναι θετικός");
                continue;
            }

            average = (double) totalMarks / modulesCount;

            if (average > 10) {
                System.out.println("Ο μέσος όρος δεν μπορεί να ξεπερνά το 10.");
                continue;
            }

            System.out.printf("Ο μέσος όρος είναι: %.2f\n", average);

            if (average >= 9) {
                System.out.println("Άριστα");
            } else if (average >= 7) {
                System.out.println("Πολύ καλά");
            } else if (average >= 5) {
                System.out.println("Καλά");
            } else {
                System.out.println("Αποτυχία");
            }
        }
    }
}