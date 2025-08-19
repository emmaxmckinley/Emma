package au.edu.QUT.distractionloggermain;

import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class Session {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Study Session");

        // Get user's goals for the session
        System.out.println("What are your goals for this study session?");
        System.out.print("- ");
        String goals = scanner.nextLine();
        System.out.println("\nGreat! You want to: " + goals);
        System.out.println("Let's help you stay focused!\n");

        // Timer selection
        System.out.println("Choose your timer option:");
        System.out.println("1. Standard Pomodoro (25 minutes work, 5 minutes break)");
        System.out.println("2. Custom timer");
        System.out.print("Enter your choice (1 or 2): ");

        int choice = scanner.nextInt();

        if (choice == 1) {
            startPomodoro();
        } else if (choice == 2) {
            startCustomTimer(scanner);
        } else {
            System.out.println("Invalid choice. Starting standard Pomodoro.");
            startPomodoro();
        }

        scanner.close();
    }

    private static void startPomodoro() throws InterruptedException {
        System.out.println("\nStarting standard Pomodoro session!");
        System.out.println("Work for 25 minutes...\n");
        countdown(25, "Work");

        System.out.println("\nTime's up! Take a 5 minute break.");
        countdown(5, "Break");

        System.out.println("\nBreak over! Ready for another session?");
    }

    private static void startCustomTimer(Scanner scanner) throws InterruptedException {
        System.out.print("\nEnter work duration in minutes: ");
        int workMinutes = scanner.nextInt();

        System.out.print("Enter break duration in minutes: ");
        int breakMinutes = scanner.nextInt();

        System.out.println("\nStarting custom timer session!");
        System.out.println("Work for " + workMinutes + " minutes...\n");
        countdown(workMinutes, "Work");

        System.out.println("\nTime's up! Take a " + breakMinutes + " minute break.");
        countdown(breakMinutes, "Break");

        System.out.println("\nBreak over! Ready for another session?");
    }

    private static void countdown(int minutes, String mode) throws InterruptedException {
        long totalSeconds = minutes * 60;

        while (totalSeconds > 0) {
            long mins = TimeUnit.SECONDS.toMinutes(totalSeconds);
            long secs = totalSeconds - TimeUnit.MINUTES.toSeconds(mins);

            System.out.printf("\r%s time remaining: %02d:%02d", mode, mins, secs);
            TimeUnit.SECONDS.sleep(1);
            totalSeconds--;
        }

        System.out.println("\r" + mode + " time complete!          ");
    }
}