# Vehicle Management System

This Java console program assigns two drivers to three vehicles. It shows how a car, a motorcycle and a truck can respond differently to the same method call. The engine methods print messages to simulate starting and stopping an engine.

## Class hierarchy

![UML class diagram showing inheritance and driver assignments](docs/diagram.jpg)

`Vehicle` is an abstract superclass. Its constructor stores the brand and year. Each subclass calls `super(brand, year)` before setting its own fields.

| Direct subclass | Additional fields | Example |
| --- | --- | --- |
| Car | doors, fuelType | Toyota, 4 doors, petrol |
| Motorcycle | hasSidecar | Honda without a sidecar |
| Truck | capacity, numAxles | Volvo, 15.5 tonnes, 3 axles |

**Abstraction and overriding.** Vehicle declares two abstract methods, `startEngine()` and `stopEngine()`. Each subclass implements both methods with its own messages. All three inherit `displayInfo()`, which prints the brand and year. The extra fields are stored but do not appear in the output.

**Composition and aggregation.** Each vehicle creates its own private nested `DriverAssignment` object. This is composition. The assignment holds a reference to an independent `Driver` object. This is aggregation. The Toyota and Honda share Abzal, while Dias is assigned to the Volvo. Clearing one assignment leaves the other assignments unchanged.

**Main and polymorphism.** Main stores the vehicles in a `Vehicle[]` array. A for-each loop starts each engine, displays the vehicle details, stops the engine and prints the driver's name and license number. Java selects the engine methods based on the actual object in each iteration.

### Access modifiers

| Modifier | Example | Purpose |
| --- | --- | --- |
| public | displayInfo() | Callers can display the vehicle details. |
| protected | brand, year | Subclasses and classes in the same package can access these fields. |
| private | name, licenseNumber | Driver controls access to its fields. |
| Default (package-private) | setDriver(Driver driver) | Main can assign a driver because it shares a package with Vehicle. |

## Compile and run

Install a JDK and make sure both `javac` and `java` are available in the terminal. Open the project root, where the src folder is located, and run the following commands.

```sh
cd src
javac *.java
java Main
```

## Program output

![Console output for Toyota, Honda and Volvo](docs/screenshots/output.jpg)

## Checks

1. Check that the three blocks appear in array order. The Toyota should show 2020, the Honda 2022 and the Volvo 2019.
2. Check that each block starts and stops the correct engine type. The first two blocks should show Abzal and the last should show Dias.
3. To test a missing driver, temporarily insert `car.setDriver(null);` just before the loop. Run the program again. The Toyota should print “No driver assigned” and the Honda should still show Abzal. Remove the test line and recompile to restore the original example.

## Reflection

Inheritance made it possible to write the brand and year output once. If the format changes, updating Vehicle changes all three blocks of output. Overriding was useful for the engine messages because a single call to `vehicle.startEngine()` produces a different message for each type without an extra condition in Main.

The tricky part of comparing protected and default access is that both allow access within this package. A subclass in a different package could still use the inherited protected fields, but it could not call the package-private setDriver method directly. This example helped distinguish access through inheritance from access through package membership.
