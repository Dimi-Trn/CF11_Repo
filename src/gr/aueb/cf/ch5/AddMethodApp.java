
package gr.aueb.cf.ch5;

/**
 *
 * Υπολογίζει το άθροισμα δύο ακεραίων με τη χρήση
 * μεθόδου
 *
 */

public class AddMethodApp {

    public static void main(String[] args) {

        int num1 = 10;
        int num2 = 20;
        int sum = 0;

        // Delegate
        sum = AddMethodApp.add(num1, num2); // Σημαίνει ότι η add ανήκει στην κλάση AddMethodApp

        // ΕΠΕΙΔΗ είμαστε όμως ήδη μέσα στην κλάση, μπορούμε να το βάλουμε σκέτο add(a, b);
        // Αν βρίσκεται σε άλλη κλάση, την καλούμε με το πλήρες όνομά της.

        System.out.println("Το άθροισμα είναι: " + sum);

    }

    public static int add(int a, int b) {  // Custom method όπου add το όνομα της μεθόδου

        // α και β είναι οι τυπικές παράμετροι και αποτελούν τι δέχονται ως δεδομένα οι μέθοδοι.
        // Εδώ αντιγράφονται οι αρχικές μεταβλητές της main και όποιες πράξεις αλλάζουν μόνο αυτές
        // μέσα στην add (είναι σε άλλο stack της μνήμης).

        // Δήλωση και αρχικοποίηση μεταβλητών
        return a + b;
    }
}
