import java.util.Random;
import java.util.Scanner;

public class HigherLow {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random random = new Random();
        int min = 1;
        int max = 10;
        int randomNum = random.nextInt(max - min + 1) + min;
        int guess = 0;
        boolean done = false;
        boolean roll = true;

        do {
            System.out.print("Enter your guess [1-10]: ");

            if(in.hasNextInt()) {
                guess = in.nextInt();
                in.nextLine();
                if(guess >=1 && guess <= 10) {
                    System.out.println("You entered: " + guess);
                    done = true;
                    if(guess == randomNum) {
                        System.out.println("You guessed right! The number is " + randomNum);
                    }
                    else if (guess > randomNum) {
                        System.out.println("You were too high! The number is " + randomNum);
                    }
                    else if (guess < randomNum) {
                        System.out.println("You were too low! The number is " + randomNum);
                    }
                }
                else {
                    System.out.println("You must enter a number 1-10.");
                }
            }
            else {
                System.out.println("You entered an invalid input.");
            }
        } while (!done);
    }
}