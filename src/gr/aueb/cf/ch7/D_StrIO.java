package gr.aueb.cf.ch7;

import java.util.Scanner;

public class D_StrIO {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1 = ""; // Υπάρχει κανονικά το κενό string στο heap, σε αντίθεση με το null
        String str2 = "";



        System.out.print("Enter a string: ");
        str1 = sc.next();  //  reads until the first whitespace (whitespace, tab, newline)
        str2 = sc.nextLine();  // reads until the first newline
    }
}
