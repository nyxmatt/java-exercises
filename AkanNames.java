import java.util.Scanner;

public class AkanNames {
    public static void main(String[] args){
        //Enum format: <enum-type-name> { <list-of-enum-values> }

        Scanner nameObj = new Scanner(System.in);
        System.out.println("What is your name?\n");
        String name = nameObj.nextLine();

        enum Day { SUN, MON, TUE, WED, THU, FRI,SAT }
        Scanner dayOfWeekObj = new Scanner(System.in);
        System.out.println("""
            Which of the week were you born?
            Note: Enter the first 3 letters of your day in Captial letters
            E.g. MON for Monday, TUE for Tuesday, WED, for Wednesday, etc.""");
        Day dayOfWeek;
        try { dayOfWeek = Day.valueOf(dayOfWeekObj.nextLine());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("""
                Your input is invalid.
                Note: Enter the first 3 letters of your day in Captial letters
                E.g. MON for Monday, TUE for Tuesday, WED, for Wednesday, etc.""");
        }

        enum Gender { M, F}
        Scanner genderObj = new Scanner(System.in);
        System.out.println("Enter your gender( M/F): ");
        Gender gender;
        try { gender = Gender.valueOf(genderObj.nextLine());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Sorry if you're non-binary, better luck next time");
        }

        enum Akan_enum { KWESI, KWADWO, KWABENA, KWAKU, YAW, KOFI, KWAME,
            ESI, ADWOA, ABENA, AKUA, YAA, AFIA, AMA;

            static Akan_enum of(Day dayOfWeek, Gender gender) {
                return switch(gender) {
                    case M -> switch (dayOfWeek) {
                        case SUN -> KWESI;
                        case MON -> KWADWO;
                        case TUE -> KWABENA;
                        case WED -> KWAKU;
                        case THU -> YAW;
                        case FRI -> KOFI;
                        case SAT -> KWAME;
                    };
                    case F -> switch(dayOfWeek) {
                        case SUN -> ESI;
                        case MON -> ADWOA;
                        case TUE -> ABENA;
                        case WED -> AKUA;
                        case THU -> YAA;
                        case FRI -> AFIA;
                        case SAT -> AMA;
                    };
                };
            }
        }

        Akan_enum AkanName = Akan_enum.of(dayOfWeek, gender);
        System.out.println("Your Akan name is: " + AkanName);
        System.out.println("Your new name is: " + name + " " + AkanName);
    }
}
