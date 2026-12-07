package vehicles;

public class Bike extends Vehicle {

    String engine;

    public Bike(String vehicleNumber, String brand,
                String model, String engine) {

        super(vehicleNumber, brand, model);
        this.engine = engine;
    }

    public void displayDetails() {

        System.out.println("\nBike Details");
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Brand          : " + brand);
        System.out.println("Model          : " + model);
        System.out.println("Engine         : " + engine);
    }
}