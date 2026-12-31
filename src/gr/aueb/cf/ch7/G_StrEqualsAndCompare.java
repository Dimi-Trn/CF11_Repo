package gr.aueb.cf.ch7;

/**
 * String equals and compare operations
 * In Java we use .equals() for comparisons
 */

public class G_StrEqualsAndCompare {

    public static void main(String[] args) {
        String s1 = "Coding Factory";
        String s2 = "Coding Factory";

        System.out.println(s1 == s2); // ισότητα δεικτών
        System.out.println(s1.equals(s2)); // ισότητα περιεχομένων

        String s3 = new String("Coding Factory");
        System.out.println(s1 == s3); //False equality
        System.out.println(s1.equals(s3)); // True equality

        System.out.println(s1.equalsIgnoreCase(s2)); // True

        //compareTo() method
        // compareTo > 0 ---> returns positive value
        // compareTo < 0 ---> returns negative value
        // compareTo = 0 ----> both equal to zero
        if (s1.compareTo(s2) > 0) {
            System.out.print("s1 > s2");
        }
         else if (s1.compareTo(s2) < 0) {
             System.out.print("s1 < s2");
        } else {    // if (s1.compareTo(s2) == 0)
             System.out.print("s1 == s2");
        }

    }

}
