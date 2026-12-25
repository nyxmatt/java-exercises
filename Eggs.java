import java.util.Scanner;

public class Eggs {
    /*This program, returns the number of  gross, dozen and left over eggs a user has from the total
    number of eggs.*/
    public static void main(String[] args) {
        Scanner stdin = new Scanner(System.in);
        System.out.println("How many eggs do you have?");
        int N = stdin.nextInt();
        int eggs = N%12;
        int dozen = N/12;
        int gross = N/144;

        if (N < 12){
            System.out.println("You have " + eggs + " eggs");
        }else if (eggs == 0 && N < 144){
            System.out.println("You have " + dozen + " dozen eggs");
        }else if (eggs != 0 && N <144) {
            System.out.println("You have " + dozen + " dozen eggs and " + eggs + "eggs");
        }else if (eggs == 0 && N >= 144) {
            System.out.println("You have " + gross + " gross eggs and " + dozen + " dozen eggs");
        }else if (eggs != 0 && N >= 144) {
            System.out.println("You have " + gross + " gross eggs and " + eggs + " dozen eggs");
        }else{
            System.out.println("You have " + gross + " gross eggs, " + dozen + " dozen eggs and " + eggs + " eggs");
        }
    }
}
