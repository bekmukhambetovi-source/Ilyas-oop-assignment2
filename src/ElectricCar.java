import java.util.Locale;

/** An electric car. It shows multi-level inheritance: Car is its direct superclass and Vehicle is its indirect superclass.*/
public class ElectricCar extends Car {
    private final double batteryCapacity;

    public ElectricCar(String brand, int year, int doors, double batteryCapacity) {
        super(brand, year, doors, "Electric");
        // Written as a negated check so that NaN is rejected too.
        if (!(batteryCapacity > 0)) {
            throw new IllegalArgumentException(
                    "Battery capacity must be positive: " + batteryCapacity);
        }
        this.batteryCapacity = batteryCapacity;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " electric car: motor is ready, no engine sound");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " electric car: motor is off");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf(Locale.US, "Battery capacity: %.1f kWh%n", batteryCapacity);
    }
}
