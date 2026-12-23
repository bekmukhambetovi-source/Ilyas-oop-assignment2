/** Driver program of the Vehicle Management System. */
public class Main {

    public static void main(String[] args) {
        // 1. Create vehicles of different types
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Harley-Davidson", 2019, true);
        Truck truck = new Truck("Volvo", 2020, 18.5, 3);
        ElectricCar electricCar = new ElectricCar("Tesla", 2024, 4, 75.0);

        // 2. Create drivers
        Driver alice = new Driver("Alice Johnson", "KZ-1001");
        Driver bob = new Driver("Bob Smith", "KZ-2002");

        // 3. Assign drivers: each of them drives two vehicles
        car.setDriver(alice);
        electricCar.setDriver(alice);
        motorcycle.setDriver(bob);
        truck.setDriver(bob);

        // 4. Store all vehicles in one array of the superclass type
        Vehicle[] vehicles = {car, motorcycle, truck, electricCar};

        runVehicles(vehicles);
        displayDrivers(vehicles);
    }

    /** Starts, describes and stops every vehicle. Java picks the overridden method. */
    private static void runVehicles(Vehicle[] vehicles) {
        System.out.println("=== Vehicles ===");
        for (Vehicle vehicle : vehicles) {
            if (vehicle != null) {
                vehicle.startEngine();
                vehicle.displayInfo();
                vehicle.stopEngine();
                System.out.println();
            }
        }
    }

    /** Prints the driver of every vehicle. */
    private static void displayDrivers(Vehicle[] vehicles) {
        System.out.println("=== Drivers ===");
        for (Vehicle vehicle : vehicles) {
            if (vehicle != null) {
                System.out.print(vehicle.getBrand() + " -> ");
                vehicle.displayDriver();
            }
        }
    }
}
