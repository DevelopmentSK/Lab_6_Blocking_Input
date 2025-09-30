import java.util.Scanner;

public class FuelCosts {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double gallons = 0, mpg = 0, pricePerGallon = 0;
        boolean valid;

        valid = false;
        do {
            System.out.print("Enter gallons of gas in the tank: ");
            if (sc.hasNextDouble()) {
                gallons = sc.nextDouble();
                valid = true;
            } else {
                System.out.println("Invalid input.");
                sc.next();
            }
        } while (!valid);

        valid = false;
        do {
            System.out.print("Enter fuel efficiency (miles per gallon): ");
            if (sc.hasNextDouble()) {
                mpg = sc.nextDouble();
                valid = true;
            } else {
                System.out.println("Invalid input.");
                sc.next();
            }
        } while (!valid);

        valid = false;
        do {
            System.out.print("Enter price per gallon: ");
            if (sc.hasNextDouble()) {
                pricePerGallon = sc.nextDouble();
                valid = true;
            } else {
                System.out.println("Invalid input.");
                sc.next();
            }
        } while (!valid);

        double cost100Miles = (100 / mpg) * pricePerGallon;
        double distanceFullTank = gallons * mpg;

        System.out.printf("Cost to drive 100 miles: $%.2f%n", cost100Miles);
        System.out.printf("Distance on full tank: %.2f miles%n", distanceFullTank);
    }
}
