import java.util.Scanner;

public class Greeting {
    //This program, asks for the name of the user, and greets the user warmly.
    public static void main(String[] args) {
        Scanner stdin = new Scanner(System.in);
        System.out.println("What is your name? \n");
        String nameL = stdin.nextLine();
        String name = nameL.toUpperCase();
        System.out.println("\nHello " + name + "! Nice to meet you :)");
    }
}
