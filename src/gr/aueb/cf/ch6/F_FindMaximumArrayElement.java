package gr.aueb.cf.ch6;

/**
 * Βρίσκει το μέγιστο στοιχείο του array
 */
public class F_FindMaximumArrayElement {

    public static void main(String[] args) {

        int[] arr = {8, 3, 15, 1, 9};     // εδώ φτιάχνεται ο πίνακας

        int pos = getMaxPosition(arr);    // εδώ τον δίνεις στη μέθοδο

        // Ο λόγος που δεν ζητάμε τιμή από τον χρήστη είναι ότι
        // ο πίνακας είναι ήδη γεμάτος από τη main, με
        // {8, 3, 15, 1, 9}. Ο αλγόριθμος δεν χρειάζεται τίποτα 0
        // άλλο: διαβάζει τα κουτιά και τα συγκρίνει. Άρα θα έχει
        //μία παράμετρο

        System.out.println("Μέγιστο: " + arr[pos] + " στη θέση " + pos);
    }

    public static int getMaxPosition(int[] arr) {
        int maxPosition = 0;
        int maxValue = arr[maxPosition];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > maxValue) {
                maxPosition = i;
                maxValue = arr[i];
            }
        }

        return maxPosition;
    }

    // alternative way
    public static int getMaxPositionV2(int[] arr) {
        int maxPosition = 0;
        int maxValue = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > maxValue) {
                maxPosition = i;
                maxValue = arr[i];
            }
        }
        return maxPosition;
    }
}