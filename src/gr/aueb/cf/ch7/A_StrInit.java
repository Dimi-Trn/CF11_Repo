package gr.aueb.cf.ch7;

/**
 * Aρχικοποίηση String. Ο πιο συχνά χρησιμοπιούμενος τύπος δεδομένων
 */

public class A_StrInit {

    public static void main(String[] args) {

        String s1 = "Coding Factory";
        String s2 = new String("Coding Factory");


        System.out.println(s1);
        System.out.printf("%s\n, s1");
        System.out.println("Length: " + s1.length());
    }
}
