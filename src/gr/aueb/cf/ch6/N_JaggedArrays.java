package gr.aueb.cf.ch6;

/**
 * Jagged arrays είναι 2D πίνακες με διαφορετική διάσταση σε κάθε γραμμή
 */

public class N_JaggedArrays {

    public static void main(String[] args) {

        int[][] arr = new int[3][];

        //Δεν αλλάζει κάτι στην διάσχιση σε σχέση με πριν

        arr[0] = new int[] { 1, 2, 3, 4, 5};
        arr[1] = new int[] { 6, 7, 8};
        arr[2] = new int[] { 9, 10, 11, 12, 14};

        //1oς τρόπος
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        //2oς τρόπος
        for (int[] row : arr) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }

}
