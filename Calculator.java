
import java.util.Scanner;

class Calculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;
        double a, b, result;

        do {
            System.out.println("\n--- CALCULATOR ---");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 4) {
                System.out.print("Enter two numbers: ");
                a = sc.nextDouble();
                b = sc.nextDouble();

                switch (choice) {
                    case 1:
                        result = a + b;
                        System.out.println("Addition = " + result);
                        break;

                    case 2:
                        result = a - b;
                        System.out.println("Subtraction = " + result);
                        break;

                    case 3:
                        result = a * b;
                        System.out.println("Multiplication = " + result);
                        break;

                    case 4:
                        if (b != 0) {
                            result = a / b;
                            System.out.println("Division = " + result);
                        } else {
                            System.out.println("Division by zero is not possible.");
                        }
                        break;
                }
            } else if (choice == 5) {
                System.out.println("Exiting Calculator...");
            } else {
                System.out.println("Invalid Choice! Try Again.");
            }

        } while (choice != 5);

        sc.close();
    }
}
