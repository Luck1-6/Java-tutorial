// Abstraction using Abstract Class
abstract class Vehicle {
    // Abstract method (must be implemented by subclasses)
    public abstract void start();

    // Concrete method
    public void stop() {
        System.out.println("Vehicle stopped.");
    }

    // Abstract method
    public abstract void accelerate();
}

// Concrete subclass
class Car extends Vehicle {
    @Override
    public void start() {
        System.out.println("Car started with key ignition.");
    }

    @Override
    public void accelerate() {
        System.out.println("Car accelerating.");
    }
}

// Another concrete subclass
class Motorcycle extends Vehicle {
    @Override
    public void start() {
        System.out.println("Motorcycle started with electric starter.");
    }

    @Override
    public void accelerate() {
        System.out.println("Motorcycle accelerating.");
    }
}

// Abstraction using Interface
interface Drivable {
    void drive(); // Abstract method by default
    void brake();
}

// Class implementing interface
class Truck implements Drivable {
    @Override
    public void drive() {
        System.out.println("Truck is driving.");
    }

    @Override
    public void brake() {
        System.out.println("Truck is braking.");
    }
}

public class AbstractionExample {
    public static void main(String[] args) {
        // Using abstract class
        Vehicle car = new Car();
        Vehicle motorcycle = new Motorcycle();

        System.out.println("Abstract Class Example:");
        car.start();
        car.accelerate();
        car.stop();

        System.out.println();
        motorcycle.start();
        motorcycle.accelerate();
        motorcycle.stop();

        // Using interface
        System.out.println("\nInterface Example:");
        Drivable truck = new Truck();
        truck.drive();
        truck.brake();
    }
}