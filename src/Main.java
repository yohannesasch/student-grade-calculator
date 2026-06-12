import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter your marks Here.");

        double math, physics, english, computer;
        String action;

        do {
            while (true) {
                System.out.print("Math: ");
                math = in.nextDouble();
                if (math <= 0 || math > 100) {
                    System.out.println("Your marks must be between 0 and 100.");
                    continue;
                }
                break;
            }

            while (true) {
                System.out.print("Physics: ");
                physics = in.nextDouble();
                if (physics < 0 || physics > 100) {
                    System.out.println("Your marks must be between 0 and 100.");
                    continue;
                }
                break;
            }
            while (true) {
                System.out.print("English: ");
                english = in.nextDouble();
                if (english <= 0 || english > 100) {
                    System.out.println("Your marks must be between 0 and 100.");
                    continue;
                }
                break;
            }
            while (true) {
                System.out.print("Computer: ");
                computer = in.nextDouble();
                if (computer <= 0 || computer > 100) {
                    System.out.println("Your marks must be between 0 and 100.");
                    continue;
                }
                break;
            }

            double sum = math + physics + english + computer;
            System.out.println("The sum: " + (math + physics + english + computer));
            double average = sum / 4;
            System.out.println("The average: " + average);

            if (average >= 90) {
                System.out.println("Grade: A");
                System.out.println("Pass");
            } else if (average >= 80) {
                System.out.println("Grade: B");
                System.out.println("Pass");
            } else if (average >= 70) {
                System.out.println("Grade: C");
                System.out.println("Pass");
            } else if (average >= 60) {
                System.out.println("Grade: D");
                System.out.println("Fail");
            } else {
                System.out.println("Grade is F");
                System.out.println("Fail");
            }
            System.out.println("Do you want to reuse this program? (y/n)");
            action = in.next().toLowerCase();
        }while (action.equals("y"));
    }



    }
