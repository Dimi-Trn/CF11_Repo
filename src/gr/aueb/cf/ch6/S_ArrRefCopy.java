package gr.aueb.cf.ch6;

public class S_ArrRefCopy {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};

        int[] arr2 = getReference(arr);

        arr2[0] = 99;

    }

    public static int[] getReference(int[] arr) {
        return arr;
    }
}
