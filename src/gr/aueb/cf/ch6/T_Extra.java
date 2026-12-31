package gr.aueb.cf.ch6;

public class T_Extra {

    public static void main(String[] args) {
        int[] numbers = {4, 8, 15, 16, 23, 42};
        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Index " + i + " -> " + numbers[i]);
            sum += numbers[i];
        }
        System.out.println("Sum: " + sum);
    }
}