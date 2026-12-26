import java.util.Scanner;

public class EggConverter {
    /*This program, returns the number of  gross, dozen and left over eggs a user has from the total
    number of eggs.*/
    public static void main(String[] args) {
        Scanner stdin = new Scanner(System.in);
        System.out.println("How many eggs do you have?");
        int N = stdin.nextInt();
        int eggs = N%12;
        int dozen = N/12;
        int gross = N/144;
        int grossr = N%144;
        if (N < 12){
            System.out.println("You have " + eggs + " eggs");
        }else if (eggs == 0 && N < 144){
            System.out.println("You have " + dozen + " dozen eggs");
        }else if (eggs != 0 && N < 144) {
            System.out.println("You have " + dozen + " dozen eggs and " + eggs + " eggs");
        }else if (grossr == 0) {
            System.out.println("You have " + gross + " gross eggs");
        }else if (grossr < 12){
            System.out.println("You have " + gross + " gross eggs and " + grossr + " eggs");
        }else if (grossr != 0 && grossr%12 == 0) {
            System.out.println("You have " + gross + " gross eggs and " + grossr/12 + " dozen eggs");
        }else {
            System.out.println("You have " + gross + " gross eggs, " + grossr/12 + " dozen eggs, and " + grossr%12 + " eggs");
        }
    }
}
