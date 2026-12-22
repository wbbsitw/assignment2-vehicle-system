// Driver class representing a driver with name and license number.
public class Driver {
    private String name;
    private String licenseNumber;

    public Driver(String name, String licenseNumber){
        this.name = name;
        this.licenseNumber = licenseNumber;
    }

    public void displayDriverInfo(){
        System.out.println("Driver Name: " + name + ", License Number: " + licenseNumber);
    }

    public String getName(){
        return name;
    }
}
