public class StringBuilderBufferExample {
    public static void main(String[] args) {
        // 1. StringBuilder (not thread-safe, faster)
        System.out.println("=== StringBuilder ===");
        StringBuilder sb = new StringBuilder("Hello");

        System.out.println("Initial: " + sb);
        sb.append(" World"); // Append
        System.out.println("After append: " + sb);

        sb.insert(5, ", Java"); // Insert at position
        System.out.println("After insert: " + sb);

        sb.replace(7, 11, "Python"); // Replace substring
        System.out.println("After replace: " + sb);

        sb.delete(5, 7); // Delete substring
        System.out.println("After delete: " + sb);

        sb.reverse(); // Reverse
        System.out.println("After reverse: " + sb);

        System.out.println("Length: " + sb.length());
        System.out.println("Capacity: " + sb.capacity());

        // 2. StringBuffer (thread-safe, slower)
        System.out.println("\n=== StringBuffer ===");
        StringBuffer sbuf = new StringBuffer("Thread-safe");

        sbuf.append(" string");
        System.out.println("StringBuffer: " + sbuf);

        // Performance comparison
        System.out.println("\n=== Performance Comparison ===");
        long startTime = System.nanoTime();
        String str = "";
        for (int i = 0; i < 10000; i++) {
            str += i; // Inefficient for large concatenations
        }
        long endTime = System.nanoTime();
        System.out.println("String concatenation time: " + (endTime - startTime) + " ns");

        startTime = System.nanoTime();
        StringBuilder sbPerf = new StringBuilder();
        for (int i = 0; i < 10000; i++) {
            sbPerf.append(i);
        }
        String result = sbPerf.toString();
        endTime = System.nanoTime();
        System.out.println("StringBuilder time: " + (endTime - startTime) + " ns");

        // 3. Converting between String and StringBuilder
        System.out.println("\n=== Conversions ===");
        String original = "Convert me";
        StringBuilder sbConvert = new StringBuilder(original);
        sbConvert.append(" to StringBuilder");
        String backToString = sbConvert.toString();
        System.out.println("Back to String: " + backToString);
    }
}