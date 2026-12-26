import java.util.Scanner;

public class ProductOfTwoNumbers {
    /*This program takes two 64-bit IEEE 754 floating-point numbers from the user and prints
      the product to stdout*/
    public static void main(String[] args) {

        Scanner num1Obj = new Scanner(System.in);
        System.out.println("Enter the first number: ");
        double num1 = num1Obj.nextDouble();

        Scanner num2Obj = new Scanner(System.in);
        System.out.println("Enter the second number: ");
        double num2 = num2Obj.nextDouble();

        double x = num1 * num2;
        System.out.printf("The product of %g and %g is: %g", num1, num2, x);
        System.out.println();
    }
}
