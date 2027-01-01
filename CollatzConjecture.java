import java.util.Scanner;

public class CollatzConjecture {
    //A simple implementation of Collatz Conjecture
    public static void main(String[] args) {
        Scanner stdin = new Scanner(System.in);
        System.out.print("Enter a positive whole number: ");
        long n = stdin.nextInt();
        int count = 1;
        StringBuilder sequence = new StringBuilder();

        while (n <= 0) {
            System.out.print(n + " is not a postive whole number. Enter a positive whole number: ");
            n = stdin.nextLong();
        }
        if (n == 1) {
            System.out.println("\nThere are 4 terms in your sequene. Your sequence is: 1 , 4 , 2 , 1");
        } else {
            while (n != 1) {
                if (sequence.length() > 0) {
                    sequence.append(" , ");
                }
                sequence.append(n);

                n = (n%2 == 0) ? (n/2) : (3*n+1);
                count ++;
            }
            System.out.println("\nThere are " + count + " terms in your sequence. Your sequence is: " + sequence + " , 1");
        }
    }
}
