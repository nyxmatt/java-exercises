import java.util.Scanner;

public class HelloCounter {
//This program prints the length of the String the user enters.
    public static void main(String[] args) {
        Scanner stringObj = new Scanner(System.in);
        System.out.println("Enter your string: ");
        String string = stringObj.nextLine();
        System.out.print("The length of the String \"" + string + "\" is: ");
        System.out.println(string.length());
    }
}
