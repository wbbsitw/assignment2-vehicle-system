// Class representing a truck, extending the Vehicle class with additional attributes for capacity and number of axles.
public class Truck extends Vehicle {
    private double capacity;
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine(){
        System.out.println(getBrand() + " truck engine started.");
    }

    @Override
    public void stopEngine(){
        System.out.println(getBrand() + " truck engine stopped.");
    }


    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Capacity: " + capacity + " tons, Axles: " + numAxles);
    }


    
}
