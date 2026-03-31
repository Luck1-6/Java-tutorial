class Student {
    // Instance variables
    String name;
    int age;
    String studentId;

    // Default constructor
    public Student() {
        this.name = "Unknown";
        this.age = 0;
        this.studentId = "N/A";
    }

    // Parameterized constructor
    public Student(String name, int age, String studentId) {
        this.name = name;
        this.age = age;
        this.studentId = studentId;
    }

    // Constructor with name and age only
    public Student(String name, int age) {
        this(name, age, "TEMP-" + name.toUpperCase());
    }

    // Copy constructor
    public Student(Student other) {
        this.name = other.name;
        this.age = other.age;
        this.studentId = other.studentId;
    }

    // Method using 'this' keyword
    public void setName(String name) {
        this.name = name;  // 'this' refers to current object
    }

    public void displayInfo() {
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
        System.out.println("Student ID: " + this.studentId);
    }
}

public class ConstructorsAndThisExample {
    public static void main(String[] args) {
        // Using different constructors
        System.out.println("=== Different Constructors ===");

        Student s1 = new Student();  // Default constructor
        System.out.println("Default constructor:");
        s1.displayInfo();

        Student s2 = new Student("Alice", 20, "S12345");  // Parameterized
        System.out.println("\nParameterized constructor:");
        s2.displayInfo();

        Student s3 = new Student("Bob", 22);  // Constructor with 2 params
        System.out.println("\nConstructor with 2 parameters:");
        s3.displayInfo();

        Student s4 = new Student(s2);  // Copy constructor
        System.out.println("\nCopy constructor:");
        s4.displayInfo();

        // Using 'this' keyword
        System.out.println("\n=== Using 'this' keyword ===");
        s1.setName("Charlie");
        s1.displayInfo();
    }
}