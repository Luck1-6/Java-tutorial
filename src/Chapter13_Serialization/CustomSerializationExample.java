import java.io.*;

class Account implements Serializable {
    private static final long serialVersionUID = 1L;

    String accountNumber;
    double balance;
    transient String pin;  // Sensitive data

    public Account(String accountNumber, double balance, String pin) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.pin = pin;
    }

    // Custom serialization
    private void writeObject(ObjectOutputStream oos) throws IOException {
        oos.defaultWriteObject();  // Serialize non-transient fields
        // Encrypt PIN before writing (simple example)
        String encryptedPin = encrypt(pin);
        oos.writeObject(encryptedPin);
    }

    // Custom deserialization
    private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
        ois.defaultReadObject();  // Deserialize non-transient fields
        // Decrypt PIN after reading
        String encryptedPin = (String) ois.readObject();
        this.pin = decrypt(encryptedPin);
    }

    private String encrypt(String data) {
        // Simple Caesar cipher for demonstration
        StringBuilder encrypted = new StringBuilder();
        for (char c : data.toCharArray()) {
            encrypted.append((char)(c + 3));
        }
        return encrypted.toString();
    }

    private String decrypt(String data) {
        // Reverse Caesar cipher
        StringBuilder decrypted = new StringBuilder();
        for (char c : data.toCharArray()) {
            decrypted.append((char)(c - 3));
        }
        return decrypted.toString();
    }

    @Override
    public String toString() {
        return "Account{accountNumber='" + accountNumber + "', balance=" + balance + ", pin='" + pin + "'}";
    }
}

public class CustomSerializationExample {
    public static void main(String[] args) {
        Account account = new Account("123456789", 1000.0, "1234");

        System.out.println("Original: " + account);

        // Serialization
        try (FileOutputStream fos = new FileOutputStream("account.ser");
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            oos.writeObject(account);
            System.out.println("Custom serialization completed");

        } catch (IOException e) {
            e.printStackTrace();
        }

        // Deserialization
        try (FileInputStream fis = new FileInputStream("account.ser");
             ObjectInputStream ois = new ObjectInputStream(fis)) {

            Account deserializedAccount = (Account) ois.readObject();
            System.out.println("Deserialized: " + deserializedAccount);

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}