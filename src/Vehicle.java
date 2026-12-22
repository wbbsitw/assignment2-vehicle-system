//Abstract class representing a vehicle with basic attributes and methods.
public abstract class Vehicle {
    private String brand;
    private int year;
    private Driver driver;

    public void assignDriver(Driver driver) {
        this.driver = driver;
    }

    // Method to display driver information if a driver is assigned.
    public void displayDriver() {
        if (driver == null) {
            System.out.println("No driver assigned.");
        } else {
            driver.displayDriverInfo();
        }
    }

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }

    public String getBrand() {
        return brand;
    }
}