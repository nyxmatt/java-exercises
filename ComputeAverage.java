import java.util.Scanner;

public class ComputeAverage {
    public static void main(String[] args) {
        //This program computes the average of the numbers input by the user

        int count = 0;
        double sum = 0;

        Scanner stdin = new Scanner(System.in);
        System.out.print("Enter the first number, enter 0 to terminate: ");
        int N = stdin.nextInt();
        while (N != 0 ) {
            count++;
            sum += N;
            System.out.print("\nEnter the next number, enter 0 to teminate:   ");
            N = stdin.nextInt();
        }

        double average = sum/count;

        if (N == 0) {
            System.out.print("\nProgram terminated.\n");
            if (count == 0) {
            } else {
                System.out.println("You entered " + count + " numbers and your average is " + average);
            }
        }
    }
}
