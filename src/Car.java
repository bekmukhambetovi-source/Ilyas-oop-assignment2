/**A car with a number of doors and a fuel type.*/
public class Car extends Vehicle {
    private final int doors;
    private final String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        if (doors <= 0) {
            throw new IllegalArgumentException("Number of doors must be positive: " + doors);
        }
        this.doors = doors;
        this.fuelType = requireText(fuelType, "Fuel type");
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " car: engine starts with a key turn");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " car: engine is off, doors are unlocked");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Doors: " + doors + ", fuel type: " + fuelType);
    }
}
