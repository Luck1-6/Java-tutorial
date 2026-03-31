public class NumberTheoryProblems {
    public static void main(String[] args) {
        // Prime Number Check
        System.out.println("=== Prime Number Check ===");
        System.out.println("Is 7 prime? " + isPrime(7));
        System.out.println("Is 15 prime? " + isPrime(15));
        System.out.println("Is 23 prime? " + isPrime(23));

        // Sieve of Eratosthenes
        System.out.println("\n=== Sieve of Eratosthenes ===");
        int[] primes = sieveOfEratosthenes(30);
        System.out.print("Primes up to 30: ");
        for (int i = 0; i < primes.length; i++) {
            if (primes[i] == 1) {
                System.out.print(i + " ");
            }
        }
        System.out.println();

        // GCD and LCM
        System.out.println("\n=== GCD and LCM ===");
        System.out.println("GCD(48, 18): " + gcd(48, 18));
        System.out.println("LCM(48, 18): " + lcm(48, 18));
        System.out.println("GCD(100, 75): " + gcd(100, 75));
        System.out.println("LCM(100, 75): " + lcm(100, 75));

        // Factorial
        System.out.println("\n=== Factorial ===");
        System.out.println("5! = " + factorial(5));
        System.out.println("10! = " + factorial(10));

        // Power Function
        System.out.println("\n=== Power Function ===");
        System.out.println("2^10 = " + power(2, 10));
        System.out.println("3^4 = " + power(3, 4));
        System.out.println("5^0 = " + power(5, 0));

        // Square Root (Binary Search)
        System.out.println("\n=== Square Root ===");
        System.out.println("√16 = " + squareRoot(16));
        System.out.println("√25 = " + squareRoot(25));
        System.out.println("√10 = " + squareRoot(10));
    }

    // Prime Number Check - O(√n)
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n <= 3) return true;
        if (n % 2 == 0 || n % 3 == 0) return false;

        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    // Sieve of Eratosthenes - O(n log log n)
    public static int[] sieveOfEratosthenes(int n) {
        int[] isPrime = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            isPrime[i] = 1;
        }
        isPrime[0] = isPrime[1] = 0;

        for (int i = 2; i * i <= n; i++) {
            if (isPrime[i] == 1) {
                for (int j = i * i; j <= n; j += i) {
                    isPrime[j] = 0;
                }
            }
        }
        return isPrime;
    }

    // GCD using Euclidean Algorithm - O(log min(a,b))
    public static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // LCM using GCD - O(log min(a,b))
    public static int lcm(int a, int b) {
        return (a * b) / gcd(a, b);
    }

    // Factorial - O(n)
    public static long factorial(int n) {
        if (n == 0 || n == 1) return 1;
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    // Power Function - O(log n)
    public static long power(int base, int exponent) {
        if (exponent == 0) return 1;

        long result = 1;
        long b = base;

        while (exponent > 0) {
            if (exponent % 2 == 1) {
                result *= b;
            }
            b *= b;
            exponent /= 2;
        }

        return result;
    }

    // Square Root using Binary Search - O(log n)
    public static double squareRoot(int n) {
        if (n == 0 || n == 1) return n;

        double low = 0, high = n;
        double precision = 0.00001;

        while (high - low > precision) {
            double mid = (low + high) / 2;
            if (mid * mid < n) {
                low = mid;
            } else {
                high = mid;
            }
        }

        return (low + high) / 2;
    }
}