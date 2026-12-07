package vehicles;

public class Car extends Vehicle {

    int seats;

    public Car(String vehicleNumber, String brand,
               String model, int seats) {

        super(vehicleNumber, brand, model);
        this.seats = seats;
    }

    public void displayDetails() {

        System.out.println("\nCar Details");
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Brand          : " + brand);
        System.out.println("Model          : " + model);
        System.out.println("Seats          : " + seats);
    }
}