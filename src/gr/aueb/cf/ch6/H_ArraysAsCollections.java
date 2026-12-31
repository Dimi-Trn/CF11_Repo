package gr.aueb.cf.ch6;

import java.util.Arrays;   // χρειάζεται για Arrays.copyOf και Arrays.toString

/**
 * Βασικές πράξεις σε συλλογές όπως οι πίνακες
 * - Filtering: κρατάω μόνο όσα ικανοποιούν μια συνθήκη
 * - Mapping:   μετατρέπω κάθε στοιχείο
 * - Reduce:    μαζεύω όλα τα στοιχεία σε μία τιμή
 */
public class H_ArraysAsCollections {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};               // ο πίνακας που θα δοκιμάσουμε

        System.out.println(Arrays.toString(filterEven(arr)));    // [2, 4, 6]
        System.out.println(Arrays.toString(mapToDouble(arr)));   // [2, 4, 6, 8, 10, 12]
        System.out.println(sum(arr));                            // 21
        System.out.println(avg(arr));                            // 3.5
    }

    // ---------- FILTER: κρατάω μόνο τους ζυγούς ----------
    public static int[] filterEven(int[] arr) {   // παίρνει πίνακα, επιστρέφει ΝΕΟ πίνακα

        if (arr == null || arr.length == 0) return new int[0];
        // αν δεν υπάρχει πίνακας ή είναι άδειος, επιστρέφω κενό πίνακα (0 κουτιά)

        int[] arrayToReturn = new int[arr.length];
        // προσωρινός πίνακας ίδιου μεγέθους (στη χειρότερη περίπτωση όλοι είναι ζυγοί)

        int count = 0;
        // πόσους ζυγούς έχω βάλει μέχρι τώρα = και η επόμενη ελεύθερη θέση

        for (int num : arr) {                    // για κάθε τιμή του αρχικού πίνακα
            if (num % 2 == 0) {                  // υπόλοιπο διά 2 ίσο με 0 → ζυγός
                arrayToReturn[count++] = num;    // Γράφει το num στο κουτί με αριθμό count.
                // + Μετά αυξάνει το count κατά 1.
            }
        }

        return Arrays.copyOf(arrayToReturn, count); // (πίνακας, νέο μήκος)
        // κόβω τον προσωρινό πίνακα και κρατάω μόνο τα πρώτα count στοιχεία
        // π.χ. {2, 4, 6, 0, 0, 0} με count = 3 → {2, 4, 6}
    }

    // ---------- MAP: διπλασιάζω κάθε στοιχείο ----------
    public static int[] mapToDouble(int[] arr) {

        if (arr == null || arr.length == 0) return new int[0];
        // αν δεν υπάρχουν δεδομένα, επιστρέφω κενό πίνακα

        int[] arrayToReturn = new int[arr.length];
        // νέος πίνακας με ΙΔΙΟ μέγεθος (κάθε στοιχείο δίνει ένα διπλάσιο)

        for (int i = 0; i < arr.length; i++) {   // χρειάζομαι τη θέση i
            arrayToReturn[i] = arr[i] * 2;       // στο κουτί i του νέου βάζω το διπλάσιο του κουτιού i
        }

        return arrayToReturn;                    // ο αρχικός πίνακας δεν άλλαξε
    }

    // ---------- REDUCE: άθροισμα ----------
    public static int sum(int[] arr) {           // int (ένας αριθμός), όχι int[]

        if (arr == null || arr.length == 0) return 0;
        // κενός πίνακας → άθροισμα 0

        int sum = 0;                             // ο «κουμπαράς» ξεκινά από 0

        for (int num : arr) {                    // για κάθε τιμή του πίνακα
            sum += num;                          // την προσθέτω στον κουμπαρά (sum = sum + num)
        }

        return sum;                              // επιστρέφω το αποτέλεσμα ΜΕΤΑ τον βρόχο
    }

    // ---------- AVG: μέσος όρος ----------
    public static double avg(int[] arr) {        // double, γιατί ο μέσος όρος μπορεί να έχει δεκαδικά

        if (arr == null || arr.length == 0) return 0;
        // αποφεύγω διαίρεση με το 0

        return sum(arr) / (double) arr.length;
        // άθροισμα διά πλήθος· το (double) κρατάει τα δεκαδικά
        // χωρίς αυτό: 7 / 2 = 3, με αυτό: 7 / 2.0 = 3.5
    }

    // ---------- Έλεγχος: είναι όλοι άρτιοι; ----------
    public static boolean areAllEven(int[] arr) {
        if (arr == null) return false;

        for (int num : arr) {
            if (num % 2 != 0) return false;
        }
        return true;
    }

    // ---------- Έλεγχος: υπάρχει κάποιος άρτιος; ----------
    public static boolean isAnyEven(int[] arr) {

        if (arr == null) return false;

        for (int num : arr) {
            if (num % 2 == 0) return true;
        }
        return false;
    }
}