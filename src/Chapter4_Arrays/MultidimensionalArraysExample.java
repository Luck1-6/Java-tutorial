import java.util.Arrays;

public class MultidimensionalArraysExample {
    public static void main(String[] args) {
        // 2D Array declaration and initialization
        System.out.println("=== 2D Arrays ===");
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("2D Array elements:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        // Accessing elements
        System.out.println("Element at [1][2]: " + matrix[1][2]);

        // 3D Array
        System.out.println("\n=== 3D Arrays ===");
        int[][][] cube = new int[2][3][4];

        // Initialize 3D array
        int value = 1;
        for (int i = 0; i < cube.length; i++) {
            for (int j = 0; j < cube[i].length; j++) {
                for (int k = 0; k < cube[i][j].length; k++) {
                    cube[i][j][k] = value++;
                }
            }
        }

        // Print 3D array
        System.out.println("3D Array elements:");
        for (int i = 0; i < cube.length; i++) {
            System.out.println("Layer " + i + ":");
            for (int j = 0; j < cube[i].length; j++) {
                for (int k = 0; k < cube[i][j].length; k++) {
                    System.out.print(cube[i][j][k] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }

        // Array methods
        System.out.println("=== Array Methods ===");
        int[] arr = {5, 2, 8, 1, 9};

        System.out.println("Original array: " + Arrays.toString(arr));

        // Sort array
        Arrays.sort(arr);
        System.out.println("Sorted array: " + Arrays.toString(arr));

        // Binary search (array must be sorted)
        int index = Arrays.binarySearch(arr, 8);
        System.out.println("Index of 8: " + index);

        // Fill array
        int[] filledArray = new int[5];
        Arrays.fill(filledArray, 42);
        System.out.println("Filled array: " + Arrays.toString(filledArray));

        // Copy array
        int[] copiedArray = Arrays.copyOf(arr, arr.length);
        System.out.println("Copied array: " + Arrays.toString(copiedArray));

        // Compare arrays
        boolean equal = Arrays.equals(arr, copiedArray);
        System.out.println("Arrays equal: " + equal);
    }
}