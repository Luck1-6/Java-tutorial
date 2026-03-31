import java.util.*;

public class AsymptoticAnalysis {
    public static void main(String[] args) {
        System.out.println("=== Asymptotic Notation Examples ===\n");

        // Big O Examples
        System.out.println("Big O Notation:");
        System.out.println("O(1) - Constant Time");
        System.out.println("O(log n) - Logarithmic Time");
        System.out.println("O(n) - Linear Time");
        System.out.println("O(n log n) - Linearithmic Time");
        System.out.println("O(n²) - Quadratic Time");
        System.out.println("O(n³) - Cubic Time");
        System.out.println("O(2^n) - Exponential Time");
        System.out.println("O(n!) - Factorial Time\n");

        // Master Theorem Examples
        System.out.println("=== Master Theorem Examples ===");
        System.out.println("T(n) = a*T(n/b) + f(n)\n");

        // Case 1: f(n) = O(n^(log_b a - ε))
        System.out.println("Case 1: f(n) = O(n^(log_b a - ε))");
        System.out.println("T(n) = Θ(n^(log_b a))");
        System.out.println("Example: T(n) = 9T(n/3) + n");
        System.out.println("a=9, b=3, log_b a = log_3 9 = 2");
        System.out.println("f(n) = n = O(n^(2-ε)) for ε=1");
        System.out.println("T(n) = Θ(n²)\n");

        // Case 2: f(n) = Θ(n^(log_b a))
        System.out.println("Case 2: f(n) = Θ(n^(log_b a))");
        System.out.println("T(n) = Θ(n^(log_b a) * log n)");
        System.out.println("Example: T(n) = 2T(n/2) + n");
        System.out.println("a=2, b=2, log_b a = 1");
        System.out.println("f(n) = n = Θ(n^1)");
        System.out.println("T(n) = Θ(n log n)\n");

        // Case 3: f(n) = Ω(n^(log_b a + ε))
        System.out.println("Case 3: f(n) = Ω(n^(log_b a + ε))");
        System.out.println("T(n) = Θ(f(n))");
        System.out.println("Example: T(n) = T(n/2) + n²");
        System.out.println("a=1, b=2, log_b a = 0");
        System.out.println("f(n) = n² = Ω(n^(0+ε)) for ε=2");
        System.out.println("T(n) = Θ(n²)\n");

        // Algorithm Analysis Examples
        System.out.println("=== Algorithm Analysis Examples ===\n");

        // Binary Search Analysis
        System.out.println("Binary Search:");
        System.out.println("Time: O(log n)");
        System.out.println("Space: O(1) or O(log n) for recursive");
        analyzeBinarySearch();

        // Quick Sort Analysis
        System.out.println("\nQuick Sort:");
        System.out.println("Best/Average: O(n log n)");
        System.out.println("Worst: O(n²)");
        System.out.println("Space: O(log n)");
        analyzeQuickSort();

        // Merge Sort Analysis
        System.out.println("\nMerge Sort:");
        System.out.println("Time: O(n log n)");
        System.out.println("Space: O(n)");
        analyzeMergeSort();

        // DFS/BFS Analysis
        System.out.println("\nGraph Traversal:");
        System.out.println("DFS/BFS Time: O(V + E)");
        System.out.println("Space: O(V)");
        analyzeGraphTraversal();

        // Amortized Analysis
        System.out.println("\n=== Amortized Analysis ===");
        System.out.println("Dynamic Array Example:");
        analyzeDynamicArray();

        // Space Complexity Examples
        System.out.println("\n=== Space Complexity Examples ===");
        System.out.println("In-place algorithms: O(1) extra space");
        System.out.println("Divide and conquer: O(log n) stack space");
        System.out.println("Graphs: O(V + E) for adjacency list");
        System.out.println("Trees: O(n) for storage");
    }

    // Binary Search Analysis
    public static void analyzeBinarySearch() {
        int[] arr = {1, 3, 5, 7, 9, 11, 13, 15};
        int target = 7;

        System.out.println("Searching for " + target + " in array of size " + arr.length);
        int result = binarySearch(arr, target);
        System.out.println("Found at index: " + result);
        System.out.println("Comparisons made: " + (int)(Math.log(arr.length) / Math.log(2)));
    }

    private static int binarySearch(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        int comparisons = 0;

        while (left <= right) {
            comparisons++;
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                System.out.println("Binary search comparisons: " + comparisons);
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        System.out.println("Binary search comparisons: " + comparisons);
        return -1;
    }

    // Quick Sort Analysis
    public static void analyzeQuickSort() {
        int[] arr = {8, 3, 1, 7, 4, 2, 9, 5, 6};
        System.out.println("Original array: " + Arrays.toString(arr));

        quickSort(arr, 0, arr.length - 1);
        System.out.println("Sorted array: " + Arrays.toString(arr));
    }

    private static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    // Merge Sort Analysis
    public static void analyzeMergeSort() {
        int[] arr = {12, 11, 13, 5, 6, 7};
        System.out.println("Original array: " + Arrays.toString(arr));

        mergeSort(arr, 0, arr.length - 1);
        System.out.println("Sorted array: " + Arrays.toString(arr));
    }

    private static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++) {
            L[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            R[j] = arr[mid + 1 + j];
        }

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    // Graph Traversal Analysis
    public static void analyzeGraphTraversal() {
        // Create a sample graph
        Map<Integer, List<Integer>> graph = new HashMap<>();
        graph.put(0, Arrays.asList(1, 2));
        graph.put(1, Arrays.asList(0, 3, 4));
        graph.put(2, Arrays.asList(0, 4));
        graph.put(3, Arrays.asList(1, 5));
        graph.put(4, Arrays.asList(1, 2, 5));
        graph.put(5, Arrays.asList(3, 4));

        System.out.println("Graph adjacency list: " + graph);
        System.out.println("BFS traversal starting from node 0:");
        bfs(graph, 0);
    }

    private static void bfs(Map<Integer, List<Integer>> graph, int start) {
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            int node = queue.poll();
            System.out.print(node + " ");

            for (int neighbor : graph.get(node)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    // Dynamic Array Amortized Analysis
    public static void analyzeDynamicArray() {
        DynamicArray arr = new DynamicArray();
        System.out.println("Dynamic Array Operations:");

        for (int i = 0; i < 10; i++) {
            arr.add(i);
            System.out.println("Added " + i + ", size: " + arr.size() + ", capacity: " + arr.capacity());
        }
    }

    static class DynamicArray {
        private int[] array;
        private int size;
        private int capacity;

        public DynamicArray() {
            capacity = 1;
            array = new int[capacity];
            size = 0;
        }

        public void add(int element) {
            if (size == capacity) {
                resize();
            }
            array[size++] = element;
        }

        private void resize() {
            capacity *= 2;
            int[] newArray = new int[capacity];
            System.arraycopy(array, 0, newArray, 0, size);
            array = newArray;
        }

        public int size() {
            return size;
        }

        public int capacity() {
            return capacity;
        }
    }
}