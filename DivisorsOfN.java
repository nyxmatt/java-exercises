import java.util.Scanner;

public class DivisorsOfN {
    /*This program computes the list of divisors of a positive integer N, and a count of the
    divisors D.*/
    public static void main(String[] args) {
        Scanner stdin = new Scanner(System.in);
        System.out.print("Enter a positive number to get the list and count of its divisors: ");
        int N = stdin.nextInt();
        long D;
        int numberOfDivisors = 0;
        StringBuilder sequence = new StringBuilder();

        for (D = 1; D <= N; D++) {
            if (N % D == 0) {
                if (sequence.length() > 0) {
                    sequence.append(", ");
                }
                sequence.append(D);
                numberOfDivisors ++;
            }
            if (D == 1000000) {
                D = 0;
            }
        }
        System.out.println("\n" + N + " has " + numberOfDivisors + " divisors.");
        System.out.println("The divisors of " + N + " are: " + sequence);
    }
}
