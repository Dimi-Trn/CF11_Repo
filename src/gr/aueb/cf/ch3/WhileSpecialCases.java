package gr.aueb.cf.ch3;

/**
 * Ειδικές περιπτώσεις της while:
 * μηδέν επαναλήψεις, μία επανάληψη, ατέρμονη επανάληψη.
 */
public class WhileSpecialCases {

    public static void main(String[] args) {
        int i = 1;

        // Zero iterations
        while (i <= 0) {
            System.out.println("Δεν μπαίνει στη while");
            i++;
        }

        // One iteration
        while (i <= 1) {
            System.out.println("Μόνο μία");
            i++;
        }

        // Infinite loop (σταμάτησέ το με το Stop)
        while (true) {
            System.out.println("Ατέρμονη επανάληψη");
        }
    }
}