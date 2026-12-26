import java.util.Scanner;

public class FirstNameLastName {
    /*This class prints out the first and last name of the user and the user's initials*/
    public static void main(String[] args) {
        Scanner stdin = new Scanner(System.in);
        System.out.println("Enter your firstname and lastname seperated by a single space");
        String name = stdin.nextLine();
        String part[] = name.split(" ");

        String firstName = part[0];
        int firstNameCount = firstName.length();
        System.out.println("\nYour firstname is: " + firstName + ", which has " + firstNameCount + " characters.");

        String lastName = part[1];
        int lastNameCount = lastName.length();
        System.out.println("Your lastname is: " + lastName + ", which has " + lastNameCount + " characters.");

        char x = firstName.charAt(0);
        char y = lastName.charAt(0);
        System.out.println("Your innitials are: " +x+y);
    }
}
