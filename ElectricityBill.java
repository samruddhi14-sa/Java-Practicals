
import java.util.Scanner;

interface Electricity {
    double calculateBill(int units);
}

class Domestic implements Electricity {

    public double calculateBill(int units) {
        return units * 5.0;
    }
}

class Commercial implements Electricity {

    public double calculateBill(int units) {
        return units * 8.0;
    }
}

class ElectricityBill {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Electricity e = null;

        System.out.println("1. Domestic Customer");
        System.out.println("2. Commercial Customer");

        System.out.print("Enter customer type: ");
        int choice = sc.nextInt();

        System.out.print("Enter electricity units: ");
        int units = sc.nextInt();

        try {

            if (units < 0) {
                throw new IllegalArgumentException(
                    "Units cannot be negative!"
                );
            }

            switch (choice) {

                case 1:
                    e = new Domestic();
                    break;

                case 2:
                    e = new Commercial();
                    break;

                default:
                    System.out.println("Invalid customer type!");
                    sc.close();
                    return;
            }

            double bill = e.calculateBill(units);

            System.out.println("Electricity Bill = Rs. " + bill);

        } catch (IllegalArgumentException ex) {

            System.out.println(ex.getMessage());

        }

        sc.close();
    }
}

