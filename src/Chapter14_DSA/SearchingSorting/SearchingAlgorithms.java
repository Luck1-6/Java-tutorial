import java.util.Arrays;

public class SearchingAlgorithms {
    public static void main(String[] args) {
        int[] arr = {2, 3, 4, 10, 40, 50, 70, 80, 90, 100};
        int target = 40;

        System.out.println("Array: " + Arrays.toString(arr));
        System.out.println("Target: " + target);

        // Linear Search
        int linearResult = linearSearch(arr, target);
        System.out.println("Linear Search result: " + (linearResult != -1 ? "Found at index " + linearResult : "Not found"));

        // Binary Search (array must be sorted)
        int binaryResult = binarySearch(arr, 0, arr.length - 1, target);
        System.out.println("Binary Search result: " + (binaryResult != -1 ? "Found at index " + binaryResult : "Not found"));

        // Binary Search using Arrays.binarySearch
        int builtInResult = Arrays.binarySearch(arr, target);
        System.out.println("Built-in Binary Search result: " + (builtInResult >= 0 ? "Found at index " + builtInResult : "Not found"));

        // Search in rotated sorted array
        int[] rotatedArr = {4, 5, 6, 7, 0, 1, 2};
        int rotatedTarget = 0;
        System.out.println("\nRotated array: " + Arrays.toString(rotatedArr));
        System.out.println("Target: " + rotatedTarget);
        int rotatedResult = searchInRotatedArray(rotatedArr, rotatedTarget);
        System.out.println("Search in rotated array: " + (rotatedResult != -1 ? "Found at index " + rotatedResult : "Not found"));
    }

    // Linear Search - O(n)
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    // Binary Search - O(log n) - Recursive
    public static int binarySearch(int[] arr, int left, int right, int target) {
        if (right >= left) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            if (arr[mid] > target) {
                return binarySearch(arr, left, mid - 1, target);
            }

            return binarySearch(arr, mid + 1, right, target);
        }

        return -1;
    }

    // Binary Search - O(log n) - Iterative
    public static int binarySearchIterative(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    // Search in rotated sorted array
    public static int searchInRotatedArray(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            // Check if left half is sorted
            if (arr[left] <= arr[mid]) {
                // Target is in left half
                if (target >= arr[left] && target < arr[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                // Right half is sorted
                if (target > arr[mid] && target <= arr[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return -1;
    }
}