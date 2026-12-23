/** A motorcycle that may have a sidecar.*/
public class Motorcycle extends Vehicle {
    private final boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " motorcycle: engine starts with a loud roar");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " motorcycle: engine is off, kickstand is down");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Sidecar: " + (hasSidecar ? "yes" : "no"));
    }
}
