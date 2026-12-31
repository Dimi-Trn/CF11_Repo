package gr.aueb.cf.ch6;

/**
 * Βρίσκει το ελάχιστο στοιχείο του array
 */
public class G_FindMinimumArrayElement {

    public static void main(String[] args) {

        int[] arr = {8, 3, 15, 1, 9};     // εδώ φτιάχνεται ο πίνακας

        int pos = getMinPosition(arr);    // εδώ τον δίνεις στη μέθοδο

        // Ο λόγος που δεν ζητάμε τιμή από τον χρήστη είναι ότι
        // ο πίνακας είναι ήδη γεμάτος από τη main, με
        // {8, 3, 15, 1, 9}. Ο αλγόριθμος δεν χρειάζεται τίποτα 0
        // άλλο: διαβάζει τα κουτιά και τα συγκρίνει. Άρα θα έχει
        //μία παράμετρο

        System.out.println("Ελάχιστο: " + arr[pos] + " στη θέση " + pos);
    }

    public static int getMinPosition(int[] arr) {  //ΤΙ ΔΙΝΕΙ ΠΙΣΩ  όνομα ( ΤΙ ΔΕΧΕΤΑΙ  όνομα_που_θα_του_δώσει )
        int minPosition = 0;
        int minValue = arr[minPosition];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < minValue) {
                minPosition = i;
                minValue = arr[i];
            }
        }

        return minPosition;
    }

    // alternative way
    public static int getMinPositionV2(int[] arr) {
        int minPosition = 0;
        int minValue = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < minValue) {
                minPosition = i;
                minValue = arr[i];
            }
        }
        return minPosition;
    }
}