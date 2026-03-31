// Method Overloading (Compile-time polymorphism)
class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }
}

// Method Overriding (Runtime polymorphism)
class Animal {
    public void makeSound() {
        System.out.println("Animal makes a sound");
    }

    public void eat() {
        System.out.println("Animal eats");
    }
}

class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Dog barks");
    }

    @Override
    public void eat() {
        System.out.println("Dog eats bones");
    }
}

class Cat extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Cat meows");
    }

    @Override
    public void eat() {
        System.out.println("Cat eats fish");
    }
}

public class OverloadingVsOverridingExample {
    public static void main(String[] args) {
        // Method Overloading
        System.out.println("=== Method Overloading (Compile-time Polymorphism) ===");
        Calculator calc = new Calculator();
        System.out.println("add(int, int): " + calc.add(5, 3));
        System.out.println("add(double, double): " + calc.add(5.5, 3.2));
        System.out.println("add(int, int, int): " + calc.add(1, 2, 3));

        // Method Overriding
        System.out.println("\n=== Method Overriding (Runtime Polymorphism) ===");
        Animal animal1 = new Dog();
        Animal animal2 = new Cat();

        animal1.makeSound();  // Calls Dog's makeSound()
        animal1.eat();        // Calls Dog's eat()

        animal2.makeSound();  // Calls Cat's makeSound()
        animal2.eat();        // Calls Cat's eat()

        // Array of Animals demonstrating polymorphism
        System.out.println("\n=== Polymorphism with Arrays ===");
        Animal[] animals = {new Dog(), new Cat(), new Dog()};
        for (Animal animal : animals) {
            animal.makeSound();
            animal.eat();
            System.out.println();
        }
    }
}