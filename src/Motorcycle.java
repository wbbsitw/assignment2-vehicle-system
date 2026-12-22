// Motorcycle class that extends the Vehicle class and adds a specific attribute for motorcycles.
public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle (String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        System.out.println(getBrand() + " motorcycle engine started.");
    }

    @Override
    public void stopEngine() {
        System.out.println(getBrand() + " motorcycle engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Has Sidecar: " + hasSidecar);
    }
}
