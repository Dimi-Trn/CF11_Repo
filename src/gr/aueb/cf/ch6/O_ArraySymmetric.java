package gr.aueb.cf.ch6;

/**
 * Ένας πίνακας είναι συμμετρικός αν διαβάζεται το ίδιο
 * από αριστερά προς τα δεξιά και από δεξιά προς τα αριστερά.
 * Για παράδειγμα, ο πίνακας {1, 2, 3, 2, 1} είναι συμμετρικός.
 * Και ο πίνακας {1, 2, 3, 3, 2, 1} είναι συμμετρικός.
 */
public class O_ArraySymmetric {

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 2, 1};       // συμμετρικός (περιττό πλήθος)
        int[] arr2 = {1, 2, 3, 3, 2, 1};    // συμμετρικός (άρτιο πλήθος)
        int[] arr3 = {1, 2, 3, 4, 1};       // ΔΕΝ είναι συμμετρικός

        System.out.println(isArraySymmetricV2(arr1));   // true
        System.out.println(isArraySymmetricV2(arr2));   // true
        System.out.println(isArraySymmetricV2(arr3));   // false
    }

    // Μέθοδος που ελέγχει αν ένας πίνακας είναι συμμετρικός
    public static boolean isArraySymmetricV2(int[] arr) {
        if (arr == null) return false;

        for (int i = 0, j = arr.length - 1; i < j; i++, j--) {
            if (arr[i] != arr[j]) {
                return false;
            }
        }
        return true;
    }
}