import java.util.Scanner;

public class CtoFconverter {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double tempC = 0.0;
        double tempF = 0.0;
        String trash = "";
        boolean done = false;

        // (C × 9/5) + 32 = 32°F

        do {
            System.out.print("Enter the temperature in Celsius: ");
            if(in.hasNextDouble()) {
                tempC = in.nextDouble();
                in.nextLine();
                tempF = (tempC * 9.5) + 32;
                System.out.println("The temperature in Fahrenheit is " + tempF);
                done = true;
            }
            else {
                trash = in.nextLine();
                System.out.println("You entered an invalid input, please enter a number, not " + trash);
            }
        } while (!done);

    }
}