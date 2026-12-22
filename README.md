# Vehicle Management System

## A. Project Overview

This Java console program manages different types of vehicles and their drivers. It was built for Assignment 2 to practise object-oriented programming.

- **Inheritance:** `Car`, `Motorcycle` and `Truck` extend `Vehicle`.
- **Abstraction:** `Vehicle` is an abstract class. It declares what every vehicle must do, and each subclass decides how.
- **"Has-a" relationship:** a `Vehicle` holds a reference to a `Driver`. A `Driver` is created separately and can be assigned to several vehicles. Because the driver can exist without the vehicle, this behaves as aggregation.

## B. Class Hierarchy

```
Vehicle (abstract)
├── Car
├── Motorcycle
└── Truck

Vehicle ──has-a──> Driver
```

| Class | Fields | Role |
|---|---|---|
| `Vehicle` | `brand`, `year`, `driver` | Abstract superclass with shared data and behaviour |
| `Car` | `doors`, `fuelType` | Passenger car |
| `Motorcycle` | `hasSidecar` | Motorcycle with or without a sidecar |
| `Truck` | `capacity`, `numAxles` | Cargo vehicle |
| `Driver` | `name`, `licenseNumber` | Driver information |
| `Main` | none | Creates the objects and runs the program |

Each subclass calls `super(brand, year)` in its constructor.

### Overridden methods

- `startEngine()` and `stopEngine()` are abstract in `Vehicle`. Each subclass prints its own message.
- `displayInfo()` is concrete in `Vehicle`. Each subclass calls `super.displayInfo()` and then adds its own details.

### Access modifiers

- All fields are `private`, so other classes cannot change them directly.
- Methods used by other classes are `public`.
- Subclasses read the brand through `getBrand()`.
- `protected` and default access were not needed in this design.

### Null safety

`displayDriver()` checks whether `driver` is `null` before using it, and prints "No driver assigned." in that case.

## C. How to Compile and Run

```bash
cd src
javac *.java
java Main
```

## D. Screenshot

![Program output](docs/screenshots/output.png)

## E. Reflection

Inheritance made the design simpler because the brand, year and driver logic are written only once, in `Vehicle`. The three subclasses only add what makes them different. Method overriding let each vehicle start and stop in its own way, while `Main` handles all of them through a single `Vehicle[]` array and one loop.

The main challenge was access control. Since `brand` is `private`, subclasses cannot read it directly. Making it `protected` would have allowed that, but it would also expose the field to subclasses and to other classes in the same package. I kept it `private` and added the `getBrand()` getter.