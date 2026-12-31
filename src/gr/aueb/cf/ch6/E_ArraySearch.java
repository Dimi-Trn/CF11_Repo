package gr.aueb.cf.ch6;

import java.util.Scanner;

/**
 * Αναζήτηση ενός στοιχείου σε έναν πίνακα
 */
public class E_ArraySearch {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}; // ο πίνακας που ψάχνουμε
        int value = 0; // εδώ θα μπει η τιμή του χρήστη
        int position = 0; // εδώ θα μπει η θέση που θα βρεθεί

        System.out.println("Εισάγετε μια τιμή αναζήτησης(ακέραιος): ");
        value = in.nextInt();
        position = getPosition(arr, value);
        position = getPosition2(arr, value);

        if (position == -1) {
            System.out.println("Η τιμή δεν βρέθηκε");
            // Είναι η τιμή που και καλά δεν άλλαξε
            // Άρα είχε αποτυχία το σενάριο του for στις μεθόδους
        } else {
            System.out.println("Τιμή: " + arr[position] + " βρέθηκε στη θέση: " + (position + 1));
        }
    }

    // Mέθοδος 1: Break

    public static int getPosition(int[] arr, int value) {
        if (arr == null) return -1;
        int positionToReturn = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == value) {
                positionToReturn = i;
                break;
                // Το break βγάζει μόνο από τον βρόχο, η μέθοδος
                // συνεχίζει. Άρα κάπου πρέπει να αποθηκεύσεις
                // την απάντηση μέχρι να φτάσεις στο τελικό return.
                // Αυτός είναι ο ρόλος του positionToReturn
            }
        }
        return positionToReturn; // Σενάριο μη επιτυχίας της 1ης
    }

    //Μέθοδος 2: με άμεσο return

    public static int getPosition2(int[] arr, int value) {
        if (arr == null) return -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == value) {
                return i;
                //Το return κάνει τη δουλειά που έκανε η μεταβλητή.
                //Δεν χρειάζεται να «κρατήσεις» την απάντηση για
                //αργότερα, αφού τη δίνεις πίσω αμέσως.
            }
        }
        return -1; // Σενάριο μη επιτυχίας της 1ης
    }
}

// Όπου κι αν βρίσκεται το return (μέσα σε if, σε βρόχο,
// σε βρόχο μέσα σε βρόχο), η μέθοδος τελειώνει αμέσως.

//Eίναι «ισχυρότερο» από το break, με την έννοια ότι βγαίνει
// από περισσότερα επίπεδα + κρατάει ακι την τιμή χωρίς να
// χρειάζεται μεταβλητή:
//
//Το break βγαίνει μόνο από τον πιο κοντινό βρόχο που το περιέχει.
//Το return βγαίνει από ολόκληρη τη μέθοδο, ανεξάρτητα από το πόσο βαθιά είναι.