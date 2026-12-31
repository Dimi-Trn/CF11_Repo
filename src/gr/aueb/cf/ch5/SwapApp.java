package gr.aueb.cf.ch5;

/**
 * Ορίζει μία μέθοδο void swap(int a, int b) η
 * οποία έχει στόχο να ανταλλάξει αμοιβαία τις
 * τιμές των a, b. Δηλαδή a -> b και το b -> a
 */
public class SwapApp {

    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        System.out.printf("Πρίν το swap: a = %d, b = %d\n", a, b);

        swap(a, b);

        System.out.printf("Mετά το swap: a = %d, b = %d\n", a, b);
    }

    /**
     *
     * Swqps the values of a and b
     *
     * @param a
     * @param b
     */

    public static void swap(int a, int b) {
        int tmp = a;
        a = b;
        b = tmp;
    }
}