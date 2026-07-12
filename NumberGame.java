import java.util.Random;
import java.util.Scanner;

public class NumberGame {

    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Create Random object
        Random random = new Random();

        // Variable to store total score
        int totalScore = 0;

        // Variable to play multiple rounds
        char playAgain;

        System.out.println("==========================================");
        System.out.println("      WELCOME TO THE NUMBER GAME");
        System.out.println("==========================================");

        do {

            // Generate random number between 1 and 100
            int randomNumber = random.nextInt(100) + 1;

            // Maximum attempts allowed
            int maxAttempts = 7;

            // Current attempt count
            int attempts = 0;

            // Check if player guessed correctly
            boolean guessedCorrectly = false;

            System.out.println("\nI have selected a number between 1 and 100.");
            System.out.println("You have " + maxAttempts + " attempts.");

            while (attempts < maxAttempts) {

                System.out.print("\nEnter your guess: ");

                // Validate input
                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid input! Please enter a number.");
                    scanner.next();
                    continue;
                }

                int guess = scanner.nextInt();
                attempts++;

                if (guess == randomNumber) {

                    guessedCorrectly = true;

                    System.out.println("\nCongratulations!");
                    System.out.println("You guessed the correct number.");

                    int score = (maxAttempts - attempts + 1) * 10;

                    totalScore += score;

                    System.out.println("Attempts Used : " + attempts);
                    System.out.println("Round Score  : " + score);

                    break;

                } else if (guess < randomNumber) {

                    System.out.println("Too Low!");

                } else {

                    System.out.println("Too High!");

                }

                System.out.println("Remaining Attempts: " + (maxAttempts - attempts));
            }

            if (!guessedCorrectly) {

                System.out.println("\nGame Over!");
                System.out.println("The correct number was: " + randomNumber);

            }

            System.out.println("\nTotal Score : " + totalScore);

            System.out.print("\nDo you want to play again? (Y/N): ");
            playAgain = scanner.next().charAt(0);

        } while (playAgain == 'Y' || playAgain == 'y');

        System.out.println("\n==========================================");
        System.out.println("        THANK YOU FOR PLAYING");
        System.out.println("==========================================");
        System.out.println("Final Score : " + totalScore);

        scanner.close();
    }
}