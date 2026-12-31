package gr.aueb.cf.ch7;

/**
 * Substring operations
 */

public class E_StrSubstring {

    public static void main(String[] args) {

        String s1 = "Coding";

        String s2 = s1.substring(0, 3); // "Cod" -- το δεξιο στοιχείο δεν περιλαμβάνεται
        String s3 = s1.substring(3);  // "ing"


        System.out.println(s2);
        System.out.println(s3);

    }
}
