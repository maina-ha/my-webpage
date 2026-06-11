import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Scientific Calculator ===");
        System.out.println("Available operations:");
        System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");
        System.out.println("5. Power (^)");
        System.out.println("6. Square root (sqrt)");
        System.out.println("7. Sine (sin)");
        System.out.println("8. Cosine (cos)");
        System.out.println("9. Tangent (tan)");
        System.out.println("0. Exit");

        while (running) {
            System.out.print("\nChoose operation (0–9): ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1: // Addition
                    System.out.print("Enter two numbers: ");
                    double a1 = scanner.nextDouble();
                    double b1 = scanner.nextDouble();
                    System.out.println("Result: " + (a1 + b1));
                    break;

                case 2: // Subtraction
                    System.out.print("Enter two numbers: ");
                    double a2 = scanner.nextDouble();
                    double b2 = scanner.nextDouble();
                    System.out.println("Result: " + (a2 - b2));
                    break;

                case 3: // Multiplication
                    System.out.print("Enter two numbers: ");
                    double a3 = scanner.nextDouble();
                    double b3 = scanner.nextDouble();
                    System.out.println("Result: " + (a3 * b3));
                    break;

                case 4: // Division
                    System.out.print("Enter two numbers: ");
                    double a4 = scanner.nextDouble();
                    double b4 = scanner.nextDouble();
                    if (b4 != 0) {
                        System.out.println("Result: " + (a4 / b4));
                    } else {
                        System.out.println("Error: Division by zero!");
                    }
                    break;

                case 5: // Power
                    System.out.print("Enter base and exponent: ");
                    double base = scanner.nextDouble();
                    double exp = scanner.nextDouble();
                    System.out.println("Result: " + Math.pow(base, exp));
                    break;

                case 6: // Square root
                    System.out.print("Enter a number: ");
                    double num = scanner.nextDouble();
                    if (num >= 0) {
                        System.out.println("Result: " + Math.sqrt(num));
                    } else {
                        System.out.println("Error: Negative input!");
                    }
                    break;

                case 7: // Sine
                    System.out.print("Enter angle in degrees: ");
                    double angleSin = scanner.nextDouble();
                    System.out.println("Result: " + Math.sin(Math.toRadians(angleSin)));
                    break;

                case 8: // Cosine
                    System.out.print("Enter angle in degrees: ");
                    double angleCos = scanner.nextDouble();
                    System.out.println("Result: " + Math.cos(Math.toRadians(angleCos)));
                    break;

                case 9: // Tangent
                    System.out.print("Enter angle in degrees: ");
                    double angleTan = scanner.nextDouble();
                    System.out.println("Result: " + Math.tan(Math.toRadians(angleTan)));
                    break;

                case 0: // Exit
                    running = false;
                    System.out.println("Exiting calculator...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        scanner.close();
    }
}

