import java.util.Arrays;
import java.util.ArrayList;

public class ArrayOperationsExample {
    public static void main(String[] args) {
        System.out.println("=== Array Operations ===");

        // Array Declaration and Initialization
        int[] arr = {5, 2, 8, 1, 9, 3};
        System.out.println("Original array: " + Arrays.toString(arr));

        // Finding maximum element
        int max = findMax(arr);
        System.out.println("Maximum element: " + max);

        // Finding minimum element
        int min = findMin(arr);
        System.out.println("Minimum element: " + min);

        // Calculating sum
        int sum = calculateSum(arr);
        System.out.println("Sum of elements: " + sum);

        // Calculating average
        double average = (double) sum / arr.length;
        System.out.println("Average: " + average);

        // Reversing array
        reverseArray(arr);
        System.out.println("Reversed array: " + Arrays.toString(arr));

        // Checking if array is sorted
        int[] sortedArr = {1, 2, 3, 4, 5};
        System.out.println("Is sorted array sorted? " + isSorted(sortedArr));
        System.out.println("Is original array sorted? " + isSorted(arr));

        System.out.println("\n=== ArrayList Operations ===");

        // ArrayList operations
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println("ArrayList: " + list);

        // Add element at specific index
        list.add(1, 15);
        System.out.println("After adding 15 at index 1: " + list);

        // Remove element
        list.remove(2);
        System.out.println("After removing element at index 2: " + list);

        // Get element
        System.out.println("Element at index 1: " + list.get(1));

        // Size
        System.out.println("Size: " + list.size());

        // Contains
        System.out.println("Contains 20? " + list.contains(20));
    }

    public static int findMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    public static int findMin(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }

    public static int calculateSum(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }

    public static void reverseArray(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static boolean isSorted(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return true;
    }
}