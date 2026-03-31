public class CombinatoricsGeometry {
    public static void main(String[] args) {
        // Binomial Coefficient
        System.out.println("=== Binomial Coefficient ===");
        System.out.println("C(5,2) = " + binomialCoefficient(5, 2));
        System.out.println("C(6,3) = " + binomialCoefficient(6, 3));
        System.out.println("C(10,4) = " + binomialCoefficient(10, 4));

        // Permutations
        System.out.println("\n=== Permutations ===");
        System.out.println("P(5,2) = " + permutations(5, 2));
        System.out.println("P(6,3) = " + permutations(6, 3));

        // Catalan Numbers
        System.out.println("\n=== Catalan Numbers ===");
        for (int i = 0; i <= 5; i++) {
            System.out.println("C_" + i + " = " + catalanNumber(i));
        }

        // Euclidean Distance
        System.out.println("\n=== Euclidean Distance ===");
        System.out.println("Distance between (0,0) and (3,4): " + euclideanDistance(0, 0, 3, 4));
        System.out.println("Distance between (1,2) and (4,6): " + euclideanDistance(1, 2, 4, 6));

        // Manhattan Distance
        System.out.println("\n=== Manhattan Distance ===");
        System.out.println("Distance between (0,0) and (3,4): " + manhattanDistance(0, 0, 3, 4));
        System.out.println("Distance between (1,2) and (4,6): " + manhattanDistance(1, 2, 4, 6));

        // Area of Triangle
        System.out.println("\n=== Area of Triangle ===");
        System.out.println("Area of triangle with points (0,0), (4,0), (0,3): " +
                          triangleArea(0, 0, 4, 0, 0, 3));

        // Matrix Operations
        System.out.println("\n=== Matrix Operations ===");
        int[][] matrix1 = {{1, 2}, {3, 4}};
        int[][] matrix2 = {{5, 6}, {7, 8}};

        System.out.println("Matrix 1:");
        printMatrix(matrix1);
        System.out.println("Matrix 2:");
        printMatrix(matrix2);

        int[][] sum = matrixAddition(matrix1, matrix2);
        System.out.println("Sum:");
        printMatrix(sum);

        int[][] product = matrixMultiplication(matrix1, matrix2);
        System.out.println("Product:");
        printMatrix(product);
    }

    // Binomial Coefficient C(n,k) - O(k) time
    public static long binomialCoefficient(int n, int k) {
        if (k > n - k) {
            k = n - k;
        }

        long result = 1;
        for (int i = 0; i < k; i++) {
            result *= (n - i);
            result /= (i + 1);
        }

        return result;
    }

    // Permutations P(n,k) = n! / (n-k)!
    public static long permutations(int n, int k) {
        if (k > n) return 0;

        long result = 1;
        for (int i = 0; i < k; i++) {
            result *= (n - i);
        }

        return result;
    }

    // Catalan Numbers - O(n^2) time
    public static long catalanNumber(int n) {
        if (n <= 1) return 1;

        long[] catalan = new long[n + 1];
        catalan[0] = catalan[1] = 1;

        for (int i = 2; i <= n; i++) {
            catalan[i] = 0;
            for (int j = 0; j < i; j++) {
                catalan[i] += catalan[j] * catalan[i - j - 1];
            }
        }

        return catalan[n];
    }

    // Euclidean Distance
    public static double euclideanDistance(int x1, int y1, int x2, int y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }

    // Manhattan Distance
    public static int manhattanDistance(int x1, int y1, int x2, int y2) {
        return Math.abs(x2 - x1) + Math.abs(y2 - y1);
    }

    // Area of Triangle using coordinates
    public static double triangleArea(int x1, int y1, int x2, int y2, int x3, int y3) {
        return Math.abs((x1 * (y2 - y3) + x2 * (y3 - y1) + x3 * (y1 - y2)) / 2.0);
    }

    // Matrix Addition
    public static int[][] matrixAddition(int[][] a, int[][] b) {
        int rows = a.length;
        int cols = a[0].length;
        int[][] result = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = a[i][j] + b[i][j];
            }
        }

        return result;
    }

    // Matrix Multiplication
    public static int[][] matrixMultiplication(int[][] a, int[][] b) {
        int rows = a.length;
        int cols = b[0].length;
        int common = a[0].length;
        int[][] result = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                for (int k = 0; k < common; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }

        return result;
    }

    // Print Matrix
    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
}