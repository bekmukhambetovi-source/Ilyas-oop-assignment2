/** A driver. Drivers exist independently of vehicles, so one driver can be assigned to several vehicles. */
public class Driver {
    private final String name;
    private final String licenseNumber;

    public Driver(String name, String licenseNumber) {
        this.name = Vehicle.requireText(name, "Driver name");
        this.licenseNumber = Vehicle.requireText(licenseNumber, "License number");
    }

    public String getName() {
        return name;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    /** Prints the driver name and license number. */
    public void displayDriverInfo() {
        System.out.println("Driver: " + name + ", license: " + licenseNumber);
    }
}
