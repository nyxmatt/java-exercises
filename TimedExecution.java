/**
  @author nyxmatt
  This class computes the time in seconds it takes to execute the lengths of the sides of a right
  angled triangle given one acute angle and the length of its corresponding opposite side.
  Note that the final time in seconds also includes the time it takes for the user to enter input,
  This does not include the time it takes for program to execute the last System.out.println()
  statement. This makes the final value of execution time dependent on the speed of the user.*/

import java.util.Scanner; //import the Scanner class
import java.lang.Math; //import the Math class

public class TimedExecution {
    public static void main(String[] args) {

        long startTime;
        long endTime;
        long execTime;
        double executionTime;

        startTime = System.nanoTime();

        Scanner acute_angleObj = new Scanner(System.in); //Creates a Scanner object.
        System.out.println("Enter acute angle value in degrees: ");
        double acute_angle_in_degrees = acute_angleObj.nextDouble(); //Reads user input.

        double acute_angle = (acute_angle_in_degrees / 180.0) *  Math.PI;
        Scanner opposite_sideObj = new Scanner(System.in);
        System.out.println("Enter the length of the corresponding opposite side in metres: ");
        double opposite_side = opposite_sideObj.nextDouble();

        double opposite_angle = Math.PI - (Math.PI/2) - acute_angle;
        // System.out.println(opposite_angle + ", " + (Math.PI / 3));
        final double sine_ratio = (Math.sin(acute_angle) / opposite_side);

        double adjacent_side = (Math.sin(opposite_angle) / sine_ratio);
        double hypotenuse = (Math.sqrt((opposite_side * opposite_side) + (adjacent_side * adjacent_side)));

        System.out.println("The length of the adjacent side is: " + adjacent_side);
        System.out.println("The length of the hypotenuse is: " + hypotenuse);

        endTime = System.nanoTime();
        execTime = endTime - startTime;
        executionTime = execTime / 1000000000.0;

        System.out.println("It takes " + executionTime + " to execute this program");
    }
}
