// Node class for LinkedList
class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

// Singly LinkedList implementation
class LinkedList {
    Node head;

    // Add element at the end
    public void append(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    // Add element at the beginning
    public void prepend(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    // Delete element by value
    public void delete(int key) {
        Node current = head;
        Node prev = null;

        // If head node itself holds the key
        if (current != null && current.data == key) {
            head = current.next;
            return;
        }

        // Search for the key
        while (current != null && current.data != key) {
            prev = current;
            current = current.next;
        }

        // If key was not found
        if (current == null) return;

        // Unlink the node
        prev.next = current.next;
    }

    // Search for an element
    public boolean search(int key) {
        Node current = head;
        while (current != null) {
            if (current.data == key) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    // Print the linked list
    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    // Get length of linked list
    public int getLength() {
        int length = 0;
        Node current = head;
        while (current != null) {
            length++;
            current = current.next;
        }
        return length;
    }
}

public class LinkedListExample {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        System.out.println("=== LinkedList Operations ===");

        // Append elements
        list.append(10);
        list.append(20);
        list.append(30);
        System.out.println("After appending 10, 20, 30:");
        list.printList();

        // Prepend element
        list.prepend(5);
        System.out.println("After prepending 5:");
        list.printList();

        // Search for element
        System.out.println("Searching for 20: " + list.search(20));
        System.out.println("Searching for 40: " + list.search(40));

        // Delete element
        list.delete(20);
        System.out.println("After deleting 20:");
        list.printList();

        // Get length
        System.out.println("Length of list: " + list.getLength());
    }
}