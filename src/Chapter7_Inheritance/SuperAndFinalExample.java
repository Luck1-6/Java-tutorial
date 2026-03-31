// Parent class
class Vehicle {
    String brand;
    int year;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }

    public final void honk() {  // Final method cannot be overridden
        System.out.println("Honk! Honk!");
    }
}

// Child class
class ElectricCar extends Vehicle {
    int batteryCapacity;

    public ElectricCar(String brand, int year, int batteryCapacity) {
        super(brand, year);  // Call parent constructor
        this.batteryCapacity = batteryCapacity;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();  // Call parent method
        System.out.println("Battery Capacity: " + batteryCapacity + " kWh");
    }

    public void charge() {
        System.out.println("Charging the electric car...");
    }
}

// Final class cannot be inherited
final class SportsCar extends Vehicle {
    boolean isConvertible;

    public SportsCar(String brand, int year, boolean isConvertible) {
        super(brand, year);
        this.isConvertible = isConvertible;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Convertible: " + isConvertible);
    }
}

// This would cause error: cannot inherit from final class
// class RacingCar extends SportsCar { }

public class SuperAndFinalExample {
    public static void main(String[] args) {
        System.out.println("=== super Keyword ===");
        ElectricCar tesla = new ElectricCar("Tesla", 2023, 75);
        tesla.displayInfo();
        tesla.charge();

        System.out.println("\n=== final Method ===");
        tesla.honk();  // Cannot override this method

        System.out.println("\n=== final Class ===");
        SportsCar ferrari = new SportsCar("Ferrari", 2022, true);
        ferrari.displayInfo();
        ferrari.honk();
    }
}