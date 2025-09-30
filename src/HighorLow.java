import java.util.Random;
import java.util.Scanner;

public class HighorLow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();
        int randomNum = rnd.nextInt(10) + 1;
        int guess = 0;
        boolean valid = false;

        do {
            System.out.print("Guess a number between 1 and 10: ");
            if (sc.hasNextInt()) {
                guess = sc.nextInt();
                if (guess >= 1 && guess <= 10) {
                    valid = true;
                } else {
                    System.out.println("Number must be between 1 and 10.");
                }
            } else {
                System.out.println("Invalid input.");
                sc.next();
            }
        } while (!valid);

        System.out.println("The number was: " + randomNum);

        if (guess < randomNum) {
            System.out.println("Your guess was too low!");
        } else if (guess > randomNum) {
            System.out.println("Your guess was too high!");
        } else {
            System.out.println("Correct! You guessed it!");
        }
    }
}
