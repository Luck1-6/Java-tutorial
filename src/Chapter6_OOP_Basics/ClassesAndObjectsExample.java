// Define a class
class Car {
    // Fields (attributes)
    String brand;
    String model;
    int year;

    // Constructor
    public Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    // Method
    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }

    // Method with return value
    public String getFullName() {
        return brand + " " + model;
    }
}

public class ClassesAndObjectsExample {
    public static void main(String[] args) {
        // Create objects (instances) of the Car class
        Car car1 = new Car("Toyota", "Camry", 2020);
        Car car2 = new Car("Honda", "Civic", 2019);

        // Call methods on objects
        System.out.println("Car 1 Info:");
        car1.displayInfo();
        System.out.println("Full Name: " + car1.getFullName());

        System.out.println("\nCar 2 Info:");
        car2.displayInfo();
        System.out.println("Full Name: " + car2.getFullName());
    }
}