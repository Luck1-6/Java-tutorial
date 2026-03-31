import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Library implements Serializable {
    private static final long serialVersionUID = 1L;

    String name;
    List<Book> books;
    Map<String, Integer> bookCountByGenre;

    public Library(String name) {
        this.name = name;
        this.books = new ArrayList<>();
        this.bookCountByGenre = new HashMap<>();
    }

    public void addBook(Book book) {
        books.add(book);
        bookCountByGenre.put(book.genre, bookCountByGenre.getOrDefault(book.genre, 0) + 1);
    }

    @Override
    public String toString() {
        return "Library{name='" + name + "', books=" + books + ", bookCountByGenre=" + bookCountByGenre + "}";
    }
}

class Book implements Serializable {
    private static final long serialVersionUID = 1L;

    String title;
    String author;
    String genre;

    public Book(String title, String author, String genre) {
        this.title = title;
        this.author = author;
        this.genre = genre;
    }

    @Override
    public String toString() {
        return "Book{title='" + title + "', author='" + author + "', genre='" + genre + "'}";
    }
}

public class CollectionSerializationExample {
    public static void main(String[] args) {
        Library library = new Library("City Library");

        library.addBook(new Book("Java Basics", "John Doe", "Programming"));
        library.addBook(new Book("Advanced Java", "Jane Smith", "Programming"));
        library.addBook(new Book("History of Rome", "Bob Johnson", "History"));

        System.out.println("Original Library: " + library);

        // Serialize
        try (FileOutputStream fos = new FileOutputStream("library.ser");
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            oos.writeObject(library);
            System.out.println("Library serialized successfully");

        } catch (IOException e) {
            e.printStackTrace();
        }

        // Deserialize
        try (FileInputStream fis = new FileInputStream("library.ser");
             ObjectInputStream ois = new ObjectInputStream(fis)) {

            Library deserializedLibrary = (Library) ois.readObject();
            System.out.println("Deserialized Library: " + deserializedLibrary);

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}