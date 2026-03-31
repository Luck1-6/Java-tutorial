import java.io.*;

class Employee implements Serializable {
    private static final long serialVersionUID = 1L;

    String name;
    int age;
    transient String password;  // This field won't be serialized
    double salary;

    public Employee(String name, int age, String password, double salary) {
        this.name = name;
        this.age = age;
        this.password = password;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{name='" + name + "', age=" + age + ", password='" + password + "', salary=" + salary + "}";
    }
}

public class TransientExample {
    public static void main(String[] args) {
        Employee emp = new Employee("Alice", 28, "secret123", 50000.0);

        System.out.println("Original object: " + emp);

        // Serialization
        try (FileOutputStream fos = new FileOutputStream("employee.ser");
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            oos.writeObject(emp);
            System.out.println("Object serialized");

        } catch (IOException e) {
            e.printStackTrace();
        }

        // Deserialization
        try (FileInputStream fis = new FileInputStream("employee.ser");
             ObjectInputStream ois = new ObjectInputStream(fis)) {

            Employee deserializedEmp = (Employee) ois.readObject();
            System.out.println("Deserialized object: " + deserializedEmp);
            System.out.println("Notice: password field is null because it was marked as transient");

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}