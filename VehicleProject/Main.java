
import vehicles.*;

class Main {

    public static void main(String[] args) {

        System.out.println("===== VEHICLE MANAGEMENT SYSTEM =====");

        // Dynamic Method Dispatch

        Vehicle v;

        // Car Object
        v = new Car("MH12AB1234", "Toyota", "Innova", 7);
        v.displayDetails();

        // Bike Object
        v = new Bike("MH12CD5678", "Honda", "Shine", "125 CC");
        v.displayDetails();

        // Truck Object
        v = new Truck("MH12EF9012", "Tata", "Prima", "10 Tons");
        v.displayDetails();
    }
}