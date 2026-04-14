import java.util.Scanner;

public class FuelCosts {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double gasTank = 0.0; // gallons in tank
        double milesPG = 0.0; // fuel efficiency / miles per gallon
        double pricePG = 0.0; // price per gallon
        double miles = 0.0;
        double poss = 0.0;
        String trash = "";
        boolean done = false;

        do {
            do {
                System.out.print("Enter the number of gallon in the tank: ");
                if (in.hasNextDouble()) {
                    gasTank = in.nextDouble();
                    in.nextLine();
                    System.out.println("The number of gallon in the tank is " + gasTank);
                    done = true;
                } else {
                    trash = in.nextLine();
                    System.out.println("You entered an invalid input. Please enter a number, not " + trash);
                }
            } while (!done);

            do {
                done = false;
                System.out.print("Enter the fuel efficiency in miles per gallon: ");
                if (in.hasNextDouble()) {
                    milesPG = in.nextDouble();
                    in.nextLine();
                    System.out.println("The fuel efficiency in miles per gallon is " + milesPG);
                    done = true;
                }
                else {
                    trash = in.nextLine();
                    System.out.println("You entered an invalid input. Please enter a number, not " + trash);
                }
            } while (!done);
            do {
                done = false;
                System.out.print("Enter the price of gas per gallon: ");
                if (in.hasNextDouble()) {
                    pricePG = in.nextDouble();
                    in.nextLine();
                    System.out.println("the price of gas per gallon is " + pricePG);
                    done = true;
                }
                else {
                    trash = in.nextLine();
                    System.out.println("You entered an invalid input. Please enter a number, not " + trash);
                }
            } while (!done);
        } while (!done);

        miles = 100 / milesPG * pricePG;
        poss = gasTank * milesPG;
        System.out.println("The cost to drive 100 miles is " + miles);
        System.out.println("The car can go " + poss + " miles on a full tank of gas");
    }
}