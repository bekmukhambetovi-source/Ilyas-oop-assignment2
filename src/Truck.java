import java.util.Locale;

/**A truck with a load capacity in tonnes and a number of axles.*/
public class Truck extends Vehicle {
    private static final int MIN_AXLES = 2;

    private final double capacity;
    private final int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        // Written as a negated check so that NaN is rejected too.
        if (!(capacity > 0)) {
            throw new IllegalArgumentException("Capacity must be positive: " + capacity);
        }
        if (numAxles < MIN_AXLES) {
            throw new IllegalArgumentException(
                    "A truck needs at least " + MIN_AXLES + " axles: " + numAxles);
        }
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " truck: heavy diesel engine starts");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " truck: engine is off, air brakes are locked");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf(Locale.US, "Capacity: %.1f t, axles: %d%n", capacity, numAxles);
    }
}
