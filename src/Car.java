// Class representing a car, which is a specific type of vehicle with additional attributes.
public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println(getBrand() + " car (" + fuelType + ") engine started.");
    }

    @Override
    public void stopEngine() {
        System.out.println(getBrand() + " car engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Doors: " + doors + ", Fuel: " + fuelType);
    }
}