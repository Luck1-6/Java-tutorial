import java.util.HashMap;
import java.util.Map;
import java.util.Hashtable;
import java.util.LinkedHashMap;

public class HashTableExample {
    public static void main(String[] args) {
        System.out.println("=== HashMap ===");
        HashMap<String, Integer> hashMap = new HashMap<>();

        // Put key-value pairs
        hashMap.put("Alice", 25);
        hashMap.put("Bob", 30);
        hashMap.put("Charlie", 35);
        System.out.println("HashMap: " + hashMap);

        // Get value by key
        System.out.println("Alice's age: " + hashMap.get("Alice"));

        // Check if key exists
        System.out.println("Contains key 'Bob': " + hashMap.containsKey("Bob"));

        // Check if value exists
        System.out.println("Contains value 30: " + hashMap.containsValue(30));

        // Remove entry
        hashMap.remove("Charlie");
        System.out.println("After removing Charlie: " + hashMap);

        // Iterate over entries
        System.out.println("All entries:");
        for (Map.Entry<String, Integer> entry : hashMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("\n=== Hashtable (Thread-safe) ===");
        Hashtable<String, String> hashtable = new Hashtable<>();
        hashtable.put("Java", "Programming Language");
        hashtable.put("Python", "Scripting Language");
        hashtable.put("C++", "Systems Language");
        System.out.println("Hashtable: " + hashtable);

        System.out.println("\n=== LinkedHashMap (Maintains insertion order) ===");
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("Z", 26);
        linkedHashMap.put("A", 1);
        linkedHashMap.put("M", 13);
        System.out.println("LinkedHashMap: " + linkedHashMap);

        System.out.println("\n=== HashTable Applications ===");

        // Word frequency counter
        String text = "the quick brown fox jumps over the lazy dog the fox is quick";
        Map<String, Integer> wordCount = new HashMap<>();

        for (String word : text.split(" ")) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        System.out.println("Word frequencies: " + wordCount);

        // Phone book
        Map<String, String> phoneBook = new HashMap<>();
        phoneBook.put("John", "123-456-7890");
        phoneBook.put("Jane", "987-654-3210");
        phoneBook.put("Bob", "555-123-4567");

        System.out.println("Phone book:");
        for (Map.Entry<String, String> entry : phoneBook.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        // Find John's number
        System.out.println("John's number: " + phoneBook.get("John"));
    }
}