// Parent class
class Shape {
    public void draw() {
        System.out.println("Drawing a shape.");
    }
}

// Child classes
class Circle extends Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a circle.");
    }
}

class Rectangle extends Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a rectangle.");
    }
}

public class PolymorphismExample {
    public static void main(String[] args) {
        // Polymorphism: Parent reference can point to child objects
        Shape shape1 = new Circle();
        Shape shape2 = new Rectangle();

        // Method call is resolved at runtime (dynamic polymorphism)
        shape1.draw(); // Calls Circle's draw method
        shape2.draw(); // Calls Rectangle's draw method

        // Array of shapes demonstrating polymorphism
        Shape[] shapes = {new Circle(), new Rectangle(), new Circle()};
        System.out.println("\nDrawing all shapes:");
        for (Shape shape : shapes) {
            shape.draw();
        }
    }
}