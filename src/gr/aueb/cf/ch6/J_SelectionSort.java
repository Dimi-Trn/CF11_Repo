package gr.aueb.cf.ch6;

/**
 * Ταξινομεί ένα πίνακα με τη μέθοδο
 * του Selection Sort.
 */
public class J_SelectionSort {

    public static void main(String[] args) {
        int[] arr = new int[] {8, 9, 6, 10, 3};
        int[] sorted = selectionSort(arr);
        //Καλεί τη μέθοδο selectionSort, περνώντας ως όρισμα τον πίνακα arr.
        // Αποθηκεύει την τιμή που επιστρέφει η μέθοδος στη μεταβλητή sorted
        for (int num : sorted) {
            System.out.print(num + " ");
        }
    }

    public static int[] selectionSort(int[] arr) {
        int minPosition;
        int minValue;

        for (int i = 0; i < arr.length - 1; i++) { //Γιατί σταματά στο length - 1; Όταν έχουν μείνει δύο στοιχεία και βάλω το μικρότερο στη θέση του, το τελευταίο είναι αυτόματα σωστό. Άρα δεν χρειάζεται γύρος για την τελευταία θέση. Με 5 στοιχεία το i παίρνει τιμές 0, 1, 2, 3.
            minPosition = i;
            minValue = arr[i];

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < minValue) {
                    minPosition = j;
                    minValue = arr[j];
                }
            }

            swap(arr, minPosition, i); // από απλά νούμερα γίνονται θέσεις του πίνακα που γίνονται swapped με την κλήση της μεθόδου
        }

        return arr;
    }

    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}


/**
 * Η εξωτερική for (i) καθορίζει ποια θέση του πίνακα θα ταξινομήσουμε σε κάθε επανάληψη.
 *
 *  Πιο συγκεκριμένα:
 *  - Ξεκινά από τη θέση 0.
 *  - Ορίζει το στοιχείο αυτής της θέσης ως προσωρινό minimum.
 *  - Επιτρέπει στην εσωτερική for να ψάξει για μικρότερο στοιχείο.
 *  - Όταν τελειώσει η αναζήτηση, γίνεται το swap.
 *  - Αυξάνει το i κατά 1 και επαναλαμβάνει όλη τη διαδικασία για την επόμενη θέση.
 *  Με απλά λόγια:
 *  - Εξωτερική for (i): Αποφασίζει πού θα τοποθετηθεί το επόμενο μικρότερο στοιχείο.
 *  - Εσωτερική for (j): Βρίσκει ποιο είναι το επόμενο μικρότερο στοιχείο.
 *  Αυτός είναι ο ρόλος της εξωτερικής for: να επαναλαμβάνει τη διαδικασία αναζήτησης και ανταλλαγής μέχρι να ταξινομηθεί ολόκληρος ο πίνακας.
 *
 */


