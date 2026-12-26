import java.util.Scanner;

public class CostOfWidgets {
    public static void main(String[] args) {
        Scanner stdin = new Scanner(System.in);
        System.out.println("\nEnter the number of widgets you'd like to buy: ");
        int numOfWidgets = stdin.nextInt();
        System.out.println("\nEnter the price of each widget you'd like to buy: GHC");
        double priceOfEachWidget = stdin.nextDouble();
        double cost = numOfWidgets*priceOfEachWidget;
        System.out.printf("\nThe total cost of widgets is GHC%1.2f", cost);
        System.out.println();
    }
}
