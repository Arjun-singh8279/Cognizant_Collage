package UpsKilling.Module3_Core_java;
import java.sql.SQLOutput;
import java.util.*;

public class Quen10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();


        // Generate random number between 1 and 100
        int secretNumber = random.nextInt(100) + 1;
        System.out.println(secretNumber);

        int guess;
        int attempts = 0;

        System.out.println("===== Number Guessing Game =====");
        System.out.println("I have selected a number between 1 and 100.");
        System.out.println("Try to guess it!");

        do {
            System.out.print("Enter your guess: ");
            guess = sc.nextInt();
            attempts++;

            if (guess > secretNumber) {
                System.out.println("Too High! Try Again.");
            } else if (guess < secretNumber) {
                System.out.println("Too Low! Try Again.");
            } else {
                System.out.println(" Congratulations! You guessed the correct number.");
                System.out.println("The number was: " + secretNumber);
                System.out.println("Total Attempts: " + attempts);
            }

        } while (guess != secretNumber);
    }
}
