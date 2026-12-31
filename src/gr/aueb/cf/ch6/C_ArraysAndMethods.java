package gr.aueb.cf.ch6;

/**
 * Πως περνάμε έναν πίνακα ως τυπική παράμετρο
 * σε μια μέθοδο και πως καλούμε μια μέθοδο περνώντας
 * πίνακα ως πραγματική παράμετρο
 */

public class C_ArraysAndMethods {

    public static void main(String[] args) {
        int[] arr = {1, 2, 7, 14, 71, 5, 100};
        /**
         * Εδώ καλείς δύο διαφορετικές μεθόδους που έχουν το ίδιο όνομα. Η
         * Java διαλέγει ποια θα τρέξει με βάση τα ορίσματα που δίνεις
         * (πόσα είναι και τι τύπου). Αυτό λέγεται overloading.
         */

        printArray(arr); // Δίνεις 1 όρισμα, άρα η Java διαλέγει τη μέθοδο Α.
        printArray(arr, 1, 5); //Δίνεις 3 ορίσματα, άρα η Java
        // διαλέγει τη μέθοδο Β. το arr πάει στον πίνακα, το 1 στο low,
        // και το 5 στο high
        printArray(arr, 2, 3);
    }

    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.println(num + " ");
        }
    }

    /**
     * Εκτυπώνει ενα slice του πίνακα με όνομα arr, απο το low εως high -1
     * To high ειναι excluded
     *
     * @param arr
     * @param low
     * @param high
     */

    public static void printArray(int[]arr, int low, int high) {
        if (arr == null) return;
        // φύλακας 1: αν δεν υπάρχει πίνακας, φύγε

        if (low < 0 || high > arr.length) return;
        // φύλακας 2: όρια εκτός πίνακα, φύγε

        if (low > high) return;
        // φύλακας 3: αντεστραμμένα όρια, φύγε

        for (int i = low; i < high; i++) {  // τρέχω τις ΘΕΣΕΙΣ από low έως high-1
            System.out.println(arr[i] + " "); // τυπώνω την ΤΙΜΗ της θέσης i
            // σε κάθε itteration
       }

    }

}
