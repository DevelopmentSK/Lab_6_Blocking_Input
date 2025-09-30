import java.util.Scanner;

public class RectangleInfo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double width = 0, height = 0;
        boolean valid;

        valid = false;
        do {
            System.out.print("Enter rectangle width: ");
            if (sc.hasNextDouble()) {
                width = sc.nextDouble();
                valid = true;
            } else {
                System.out.println("Invalid input.");
                sc.next();
            }
        } while (!valid);

        valid = false;
        do {
            System.out.print("Enter rectangle height: ");
            if (sc.hasNextDouble()) {
                height = sc.nextDouble();
                valid = true;
            } else {
                System.out.println("Invalid input.");
                sc.next();
            }
        } while (!valid);

        double area = width * height;
        double perimeter = 2 * (width + height);
        double diagonal = Math.sqrt(width * width + height * height);

        System.out.printf("Area: %.2f%n", area);
        System.out.printf("Perimeter: %.2f%n", perimeter);
        System.out.printf("Diagonal: %.2f%n", diagonal);
    }
}
