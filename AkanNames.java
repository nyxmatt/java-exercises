import java.util.Scanner;

public class AkanNames {
    public static void main(String[] args){
        //Enum format: <enum-type-name> { <list-of-enum-values> }

        Scanner nameObj = new Scanner(System.in);
        System.out.println("What is your name?\n");
        String nameL = nameObj.nextLine();
        String name = nameL.toUpperCase();

        enum Day { SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY }
        Scanner dayOfWeekObj = new Scanner(System.in);
        System.out.print("\n");
        System.out.println("Which day of the week were you born?\n");
        String dayOfWeekL = dayOfWeekObj.nextLine();
        Day dayOfWeek = null;
        try {
            dayOfWeek = dayOfWeekL == null || dayOfWeekL.isBlank() ? null : Day.valueOf(dayOfWeekL.toUpperCase());
        } catch (IllegalArgumentException e) {
            System.out.print("\n");
            throw new IllegalArgumentException("Your input is invalid. " + dayOfWeekL + " is not a valid Day");
        }

        enum Gender { M, F}
        Scanner genderObj = new Scanner(System.in);
        System.out.println("\nEnter your gender( M/F): \n");
        String genderL = genderObj.nextLine();
        Gender gender = null;
        try {
            gender = genderL == null | genderL.isBlank() ? null : Gender.valueOf(genderL.substring(0, 1).toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("\nPlease enter M/F.\nSorry you're non-binary, better luck next time\n");
        }

        enum Akan_enum { KWESI, KWADWO, KWABENA, KWAKU, YAW, KOFI, KWAME,
                           ESI, ADWOA, ABENA, AKUA, YAA, AFIA, AMA;

            static Akan_enum of(Day dayOfWeek, Gender gender) {
                return switch(gender) {
                    case M -> switch (dayOfWeek) {
                        case SUNDAY -> KWESI;
                        case MONDAY -> KWADWO;
                        case TUESDAY -> KWABENA;
                        case WEDNESDAY -> KWAKU;
                        case THURSDAY -> YAW;
                        case FRIDAY -> KOFI;
                        case SATURDAY -> KWAME;
                    };
                    case F -> switch(dayOfWeek) {
                        case SUNDAY -> ESI;
                        case MONDAY -> ADWOA;
                        case TUESDAY -> ABENA;
                        case WEDNESDAY -> AKUA;
                        case THURSDAY -> YAA;
                        case FRIDAY -> AFIA;
                        case SATURDAY -> AMA;
                    };
                };
            }
        }

        Akan_enum AkanName = Akan_enum.of(dayOfWeek, gender);
        System.out.println("\nYour Akan name is: " + AkanName);
        System.out.println("Your new name is: " + name + " " + AkanName + "\n");
    }
}
