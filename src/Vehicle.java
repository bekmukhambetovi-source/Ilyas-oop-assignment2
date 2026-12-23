/** Abstract superclass for all vehicles. It stores the common data and leaves the engine behaviour to the subclasses. */
public abstract class Vehicle {
    private static final int FIRST_CAR_YEAR = 1886;

    // protected: subclasses can read these fields directly
    protected final String brand;
    protected final int year;

    // private: the driver can be changed only through setDriver()
    private Driver driver;

    public Vehicle(String brand, int year) {
        if (year < FIRST_CAR_YEAR) {
            throw new IllegalArgumentException(
                    "Year must be " + FIRST_CAR_YEAR + " or later: " + year);
        }
        this.brand = requireText(brand, "Brand");
        this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    /** Prints the vehicle brand and year. */
    public void displayInfo() {
        System.out.println("Brand: " + brand + ", year: " + year);
    }

    public String getBrand() {
        return brand;
    }

    public int getYear() {
        return year;
    }

    public Driver getDriver() {
        return driver;
    }

    /** Assigns a driver to this vehicle. Passing null removes the current driver. */
    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    /** Prints the driver of this vehicle, or a message if there is no driver. */
    public void displayDriver() {
        if (driver == null) {
            System.out.println("No driver assigned");
        } else {
            driver.displayDriverInfo();
        }
    }

    // default access (no modifier): a helper shared by the classes of this package
    static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
        return value.trim();
    }
}
