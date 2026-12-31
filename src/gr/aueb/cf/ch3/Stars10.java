package gr.aueb.cf.ch3;

public class Stars10 {

    static void main(String[]args) {

        int i = 1;
        int j = 10;

        while (i <=50) {
            System.out.print("*");
            // ("Ή βήμα i++ για 50 αστεράκια")
            i = i + 3;

        }

        System.out.print("\n");

        while (j >= 1) {
            System.out.print("T");
            j--;
        }
    }
}
