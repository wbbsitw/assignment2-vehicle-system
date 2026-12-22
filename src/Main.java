public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2020, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Harley-Davidson", 2019, false);
        Truck truck = new Truck("Volvo", 2021, 10, 4);

        Driver driver1 = new Driver("Nurbolat", "D123456");
        Driver driver2 = new Driver("Aidos", "D654321");

        car.assignDriver(driver1);
        motorcycle.assignDriver(driver2);
        truck.assignDriver(driver1);

        Vehicle[] vehicles = { car, motorcycle, truck };
        // Loop through each vehicle, start the engine, display information, display
        // driver info, and stop the engine.
        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayInfo();
            v.displayDriver();
            v.stopEngine();
            System.out.println("-------------------");
        }
    }
}
