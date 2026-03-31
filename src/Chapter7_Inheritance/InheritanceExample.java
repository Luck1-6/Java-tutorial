// Parent class
class Animal {
    String name;

    public Animal(String name) {
        this.name = name;
    }

    public void eat() {
        System.out.println(name + " is eating.");
    }

    public void sleep() {
        System.out.println(name + " is sleeping.");
    }
}

// Child class inheriting from Animal
class Dog extends Animal {
    public Dog(String name) {
        super(name); // Call parent constructor
    }

    // Override parent method
    @Override
    public void eat() {
        System.out.println(name + " is eating dog food.");
    }

    // New method specific to Dog
    public void bark() {
        System.out.println(name + " is barking.");
    }
}

// Another child class
class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    @Override
    public void eat() {
        System.out.println(name + " is eating cat food.");
    }

    public void meow() {
        System.out.println(name + " is meowing.");
    }
}

public class InheritanceExample {
    public static void main(String[] args) {
        // Create objects of child classes
        Dog dog = new Dog("Buddy");
        Cat cat = new Cat("Whiskers");

        // Call inherited methods
        dog.eat();
        dog.sleep();
        dog.bark();

        System.out.println();

        cat.eat();
        cat.sleep();
        cat.meow();
    }
}