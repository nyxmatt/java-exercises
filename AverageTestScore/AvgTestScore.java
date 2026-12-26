import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class AvgTestScore {
    public static void main(String[] args) throws FileNotFoundException {

        try (Scanner fileInput = new Scanner(new File("exam_scores.txt"))) {
            String name = fileInput.nextLine();
            System.out.println(name);

            int subjLineNumber = 0;
            int total = 0;

            while (fileInput.hasNextLine()) {
                String line = fileInput.nextLine();
                Scanner subjLine = new Scanner(line);

                String subj = subjLine.next();
                subjLine.next();
                int x = subjLine.nextInt();
                System.out.println("Your score for " + subj + " is " + x);

                total += x;
                subjLineNumber++;
            }
            double average = total/3;
            System.out.println("Your total score is " + total + " and your average is " +average);
        }

    }
}
