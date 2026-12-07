package vehicles;

public abstract class Vehicle {

    String vehicleNumber;
    String brand;
    String model;

    Vehicle(String vehicleNumber, String brand, String model) {

        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.model = model;
    }

   public abstract void displayDetails();
}