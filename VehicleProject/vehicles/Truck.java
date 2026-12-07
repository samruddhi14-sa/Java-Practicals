package vehicles;

public class Truck extends Vehicle {

    String loadCapacity;

    public Truck(String vehicleNumber, String brand,
                 String model, String loadCapacity) {

        super(vehicleNumber, brand, model);
        this.loadCapacity = loadCapacity;
    }

    public void displayDetails() {

        System.out.println("\nTruck Details");
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Brand          : " + brand);
        System.out.println("Model          : " + model);
        System.out.println("Load Capacity  : " + loadCapacity);
    }
}