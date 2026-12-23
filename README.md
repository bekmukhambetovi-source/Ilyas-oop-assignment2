# Assignment 2: Vehicle Management System

## A. Project Overview

This Java console program manages vehicles of different types and their drivers. It creates several vehicles, assigns drivers to them, stores all vehicles in one array and processes them in a loop.

The project uses four main OOP ideas:

- **Inheritance:** `Car`, `Motorcycle` and `Truck` extend `Vehicle` and reuse its fields and methods. `ElectricCar` extends `Car`, which adds one more level.
- **Abstraction:** `Vehicle` is an abstract class. It says that every vehicle can start and stop its engine, but each subclass decides how.
- **Composition and aggregation:** each `Vehicle` has a `Driver` object, and one `Driver` can be assigned to several vehicles.
- - **Encapsulation:** most fields are `private`, while `brand` and `year` are `protected` for the subclasses. Constructors check the data, and the driver can be changed only through `setDriver()`.

## B. Class Hierarchy

![UML class diagram](docs/uml-diagram.png)

### Superclass and subclasses

| Class | Extends | Own fields |
|---|---|---|
| `Vehicle` (abstract) | – | `brand`, `year`, `driver` |
| `Car` | `Vehicle` | `doors`, `fuelType` |
| `Motorcycle` | `Vehicle` | `hasSidecar` |
| `Truck` | `Vehicle` | `capacity` (tonnes), `numAxles` |
| `ElectricCar` (bonus) | `Car` | `batteryCapacity` (kWh) |

- **Direct inheritance:** `Vehicle` is the direct superclass of `Car`, `Motorcycle` and `Truck`.
- **Indirect inheritance:** `ElectricCar` inherits from `Vehicle` through `Car`.
- **Constructor chaining:** every subclass constructor first calls `super(...)`. For an electric car the chain is `ElectricCar` → `Car` → `Vehicle`.

### Overridden methods

| Method | In `Vehicle` | In the subclasses |
|---|---|---|
| `startEngine()` | abstract | each class prints its own start message |
| `stopEngine()` | abstract | each class prints its own stop message |
| `displayInfo()` | prints brand and year | calls `super.displayInfo()` and adds the fields of the subclass |

### Driver and its relationship with Vehicle

`Driver` stores `name` and `licenseNumber` and prints them in `displayDriverInfo()`.

- **Composition (a vehicle has a driver):** each `Vehicle` keeps a `Driver` object in a private field.
- **Aggregation (a driver is shared):** drivers are created separately and assigned with `setDriver()`. In `Main`, Alice drives the Toyota and the Tesla, and Bob drives the Harley-Davidson and the Volvo. A driver continues to exist without the vehicle.

If a vehicle has no driver, `displayDriver()` prints `No driver assigned`, so there is no `NullPointerException`.

### Access modifiers

| Modifier | Where it is used | Why |
|---|---|---|
| `private` | `driver` and all fields of the subclasses and `Driver` | only the class itself can use them |
| `protected` | `brand`, `year` | subclasses use them in their messages |
| default (no modifier) | `Vehicle.requireText()` | a helper for the classes of the same package |
| `public` | constructors and main methods | can be used from everywhere |

In Java, `protected` members are also accessible inside the same package.

## C. Instructions to Compile and Run

A Java Development Kit (JDK) 8 or newer is required.

```bash
cd src
javac *.java
java Main
```

To run the tests, use these commands from the project folder:

```bash
javac -d out src/*.java test/*.java
java -cp out VehicleTest
```

The tests check each subclass separately, the overridden methods, constructor chaining, the driver relationships, the vehicle array and invalid data.

## D. Screenshots

Program output with all vehicles and their drivers:

![Program output](docs/screenshots/program-output.png)

Test results:

![Test results](docs/screenshots/test-output.png)

## E. Reflection

## E. Reflection

Inheritance made the design simpler because `brand`, `year` and the driver are written only once in `Vehicle`. `Car`, `Motorcycle` and `Truck` reuse them and add only their own fields. Method overriding helped customize the behavior: the loop in `Main` calls the same `startEngine()` for every vehicle, but each class prints its own message.
The main difficulty was choosing between `protected` and default access. I used `protected` for `brand` and `year` because the subclasses need them, and default access for `requireText()` because only classes in the same package use it. All my classes are in one package, so both levels work almost the same here. The real difference appears when a subclass is in another package: it can use `protected` members, but not default ones.
