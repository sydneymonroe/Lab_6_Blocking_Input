import java.util.Scanner;

public class RectangleInfo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double height = 0.0;
        double width = 0.0;
        double area = 0.0;
        double diagonal = 0.0;
        String trash = "";
        boolean done = false;

        do {
            System.out.print("Enter the height of the rectangle: ");
            if (in.hasNextDouble()) {
                height = in.nextDouble();
                in.nextLine();
                System.out.println("The length of the rectangle is " + height);
                done = true;
            }
            else {
                trash = in.nextLine();
                System.out.println("You entered an invalid input. Please enter a number, not " + trash);
            }
        } while (!done);

        do {
            done = false;
            System.out.print("Enter the width of the rectangle: ");
            if (in.hasNextDouble()) {
                width = in.nextDouble();
                in.nextLine();
                System.out.println("The width of the rectangle is  " + width);
                done = true;
            }
            else {
                trash = in.nextLine();
                System.out.println("You entered an invalid input. Please enter a number, not " + trash);
            }
        } while (!done);

        area = width * height;
        diagonal = Math.sqrt(Math.pow(height, 2) + Math.pow(width, 2)); // :/

        System.out.println("The area of the rectangle is " + area);
        System.out.println("The diagonal of the rectangle is " + diagonal);

    }
}