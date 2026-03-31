import java.util.LinkedList;
import java.util.Queue;

public class QueueExample {
    public static void main(String[] args) {
        // Using Java's LinkedList as Queue
        Queue<Integer> queue = new LinkedList<>();

        System.out.println("=== Queue Operations ===");

        // Add elements (enqueue)
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        System.out.println("Queue after adding 10, 20, 30: " + queue);

        // Peek (view front element without removing)
        System.out.println("Front element (peek): " + queue.peek());

        // Remove elements (dequeue)
        System.out.println("Dequeued: " + queue.poll());
        System.out.println("Queue after dequeue: " + queue);

        // Check if empty
        System.out.println("Is queue empty? " + queue.isEmpty());

        // Size
        System.out.println("Queue size: " + queue.size());

        System.out.println("\n=== Queue Applications ===");

        // Application 1: Print level order of a simple structure
        System.out.println("Level order simulation:");
        Queue<String> levelOrder = new LinkedList<>();
        levelOrder.offer("Root");
        levelOrder.offer("Left");
        levelOrder.offer("Right");

        while (!levelOrder.isEmpty()) {
            System.out.println("Processing: " + levelOrder.poll());
        }

        // Application 2: Josephus Problem simulation
        System.out.println("\nJosephus Problem (n=7, k=3):");
        System.out.println("Survivor: " + josephusProblem(7, 3));
    }

    // Josephus Problem: n people in circle, every kth person eliminated
    public static int josephusProblem(int n, int k) {
        Queue<Integer> queue = new LinkedList<>();

        // Add people to queue (1 to n)
        for (int i = 1; i <= n; i++) {
            queue.offer(i);
        }

        while (queue.size() > 1) {
            // Move k-1 people to the back
            for (int i = 1; i < k; i++) {
                queue.offer(queue.poll());
            }
            // Eliminate the kth person
            System.out.println("Eliminated: " + queue.poll());
        }

        return queue.poll(); // Last remaining person
    }
}