package gr.aueb.cf.ch11;

public class Main {

    public static void main(String[] args) {
        Student alice = new Student(); //default constructor
        Student bob = new Student();  //default constructor


        alice.id = 1;
        alice.firstname = "Alice";
        alice.lastname = "Wonderland";

        System.out.println("id: " + alice.id);
        System.out.println("firstname: " + alice.firstname);
        System.out.println("lastname: " + alice.lastname);

    }
}
