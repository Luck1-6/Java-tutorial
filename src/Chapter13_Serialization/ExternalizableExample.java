import java.io.*;

class Product implements Externalizable {
    private static final long serialVersionUID = 1L;

    String name;
    double price;
    int quantity;

    // No-arg constructor required for Externalizable
    public Product() {}

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // Custom externalization
    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        // Write fields in custom order or format
        out.writeUTF(name);
        out.writeDouble(price);
        out.writeInt(quantity);
        // Could add validation or transformation here
    }

    // Custom externalization
    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        // Read fields in the same order
        this.name = in.readUTF();
        this.price = in.readDouble();
        this.quantity = in.readInt();
        // Could add validation or transformation here
    }

    @Override
    public String toString() {
        return "Product{name='" + name + "', price=" + price + ", quantity=" + quantity + "}";
    }
}

public class ExternalizableExample {
    public static void main(String[] args) {
        Product product = new Product("Laptop", 999.99, 5);

        System.out.println("Original: " + product);

        // Serialization
        try (FileOutputStream fos = new FileOutputStream("product.ser");
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            oos.writeObject(product);
            System.out.println("Externalizable serialization completed");

        } catch (IOException e) {
            e.printStackTrace();
        }

        // Deserialization
        try (FileInputStream fis = new FileInputStream("product.ser");
             ObjectInputStream ois = new ObjectInputStream(fis)) {

            Product deserializedProduct = (Product) ois.readObject();
            System.out.println("Deserialized: " + deserializedProduct);

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}