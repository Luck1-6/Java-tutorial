import java.io.*;
import java.util.ArrayList;
import java.util.List;

class Student implements Serializable {
    // Without serialVersionUID, JVM generates one
    // But it's better to explicitly define it for version control

    String name;
    int age;
    List<String> subjects;

    public Student(String name, int age, List<String> subjects) {
        this.name = name;
        this.age = age;
        this.subjects = subjects;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age + ", subjects=" + subjects + "}";
    }
}

class StudentV2 implements Serializable {
    private static final long serialVersionUID = 2L;  // Changed version

    String name;
    int age;
    List<String> subjects;
    String grade;  // New field

    public StudentV2(String name, int age, List<String> subjects, String grade) {
        this.name = name;
        this.age = age;
        this.subjects = subjects;
        this.grade = grade;
    }

    @Override
    public String toString() {
        return "StudentV2{name='" + name + "', age=" + age + ", subjects=" + subjects + ", grade='" + grade + "'}";
    }
}

public class SerialVersionUIDExample {
    public static void main(String[] args) {
        // Create Student object
        List<String> subjects = new ArrayList<>();
        subjects.add("Math");
        subjects.add("Science");
        Student student = new Student("Bob", 20, subjects);

        System.out.println("Original Student: " + student);

        // Serialize
        try (FileOutputStream fos = new FileOutputStream("student.ser");
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            oos.writeObject(student);
            System.out.println("Student serialized");

        } catch (IOException e) {
            e.printStackTrace();
        }

        // Try to deserialize as StudentV2 (different serialVersionUID)
        try (FileInputStream fis = new FileInputStream("student.ser");
             ObjectInputStream ois = new ObjectInputStream(fis)) {

            StudentV2 deserializedStudent = (StudentV2) ois.readObject();
            System.out.println("Deserialized as StudentV2: " + deserializedStudent);

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Deserialization failed: " + e.getMessage());
            System.out.println("This happens because serialVersionUID doesn't match");
        }
    }
}