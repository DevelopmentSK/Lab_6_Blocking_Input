import java.util.Scanner;

public class CtoFConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double celsius = 0;
        boolean valid = false;

        do {
            System.out.print("Enter temperature in Celsius: ");
            if (sc.hasNextDouble()) {
                celsius = sc.nextDouble();
                valid = true;
            } else {
                System.out.println("Invalid input. Please enter a number.");
                sc.next();
            }
        } while (!valid);

        double fahrenheit = (celsius * 9 / 5) + 32;
        System.out.printf("Celsius %.2f = Fahrenheit %.2f%n", celsius, fahrenheit);
    }
}
