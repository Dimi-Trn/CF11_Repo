package gr.aueb.cf.ch7;

/**
 * SCP (String Constant Pool) is a special memory area in the heap
 * where string literals are stored.
 */

public class C_StrSCP {

    public static void main(String[] args) {
        String s1 = "Coding Factory"; // τα s1 k s2 γινονται δέικτες και το coding
        String s2 = "Coding Factory"; // factory γινεται unique (2 δείκτες απο το στακ δείχνουν την μία θέση του Coding Factory στο Heap

        s2 = "Coding Plus"; // no side effect for s1,because strings are immutable

    }
}
