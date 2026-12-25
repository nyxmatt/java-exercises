import java.util.Scanner;

public class Amount {
    /*This program, asks the unit for the number of notes/coins per Ghana cedi
    denomination the user has, and computes the total Amount the user has.*/
    public static void main(String[] args) {
        System.out.println("All input must be whole numbrs. Doing otherwise, results in an error.");
        Scanner stdin = new Scanner(System.in);
        System.out.println("How many GHC200 notes do you have?");
        int notes200 = stdin.nextInt();
        double notes200f = notes200;
        System.out.println("\nHow many GHC100 notes do you have?");
        int notes100 = stdin.nextInt();
        double notes100f = notes100;
        System.out.println("\nHow many GHC50 notes do you have?");
        int notes50 = stdin.nextInt();
        double notes50f = notes50;
        System.out.println("\nHow many GHC20 notes do you have?");
        int notes20 = stdin.nextInt();
        double notes20f = notes20;
        System.out.println("\nHow many GHC10 notes do you have?");
        int notes10 = stdin.nextInt();
        double notes10f = notes10;
        System.out.println("\nHow many GHC5 notes do you have?");
        int notes5 = stdin.nextInt();
        double notes5f = notes5;
        System.out.println("\nHow many GHC2 notes do you have?");
        int notes2 = stdin.nextInt();
        double notes2f = notes2;
        System.out.println("\nHow many GHC1 notes do you have?");
        int notes1 = stdin.nextInt();
        double notes1f = notes1;
        double notesTotal = 200*notes200f+100*notes100f+50*notes50f+20*notes20f+10*notes10f+5*notes5f+2*notes2f+1*notes1f;

        System.out.println("\nHow many GHC2 coins do you have?");
        int coins2 = stdin.nextInt();
        double coins2f = coins2;
        System.out.println("\nHow many GHC1 coins do you have?");
        int coins1 = stdin.nextInt();
        double coins1f = coins1;
        System.out.println("\nHow many 50 pessewas coins do you have?");
        int coins05 = stdin.nextInt();
        double coins05f = coins05;
        System.out.println("\nHow many 20 pessewas coins do you have?");
        int coins02 = stdin.nextInt();
        double coins02f = coins02;
        System.out.println("\nHow many 10 pessewas coins do you have?");
        int coins01 = stdin.nextInt();
        double coins01f = coins01;
        System.out.println("\nHow many 5 pessewas coins do you have?");
        int coins005 = stdin.nextInt();
        double coins005f = coins005;
        System.out.println("\nHow many 1 pessewas coins do you have?");
        int coins001 = stdin.nextInt();
        double coins001f = coins001;
        double coinsTotal = 2*coins2f+1*coins1f+0.5*coins05f+0.2*coins02f+0.1*coins01f+0.05*coins005f+0.01*coins001f;

        double amount = notesTotal + coinsTotal;
        System.out.printf("\nYou have GHC%.2f\n", amount);
    }
}
