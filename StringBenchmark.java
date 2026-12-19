public class StringBenchmark {
    public static void main(String[] args) {
        int iterations = 100_000;
        long startTime, endTime;

        // 1. Benchmarking String
        startTime = System.nanoTime();
        String str = "";
        for (int i = 0; i < iterations; i++) {
            str += "a"; // Creates a new String object on EVERY iteration
        }
        endTime = System.nanoTime();
        System.out.println("String time:        " + startTime);
        System.out.println("End time:        " + endTime);
        System.out.println("String time:        " + (endTime - startTime) / 1_000_000 + " ms");

        // 2. Benchmarking StringBuffer
        startTime = System.nanoTime();
        StringBuffer sbf = new StringBuffer();
        for (int i = 0; i < iterations; i++) {
            sbf.append("a"); // Modifies existing buffer (with thread-safety lock)
        }
        endTime = System.nanoTime();
        System.out.println("StringBuffer time:  " + (endTime - startTime) / 1_000_000 + " ms");

        // 3. Benchmarking StringBuilder
        startTime = System.nanoTime();
        StringBuilder sbd = new StringBuilder();
        for (int i = 0; i < iterations; i++) {
            sbd.append("a"); // Modifies existing buffer (no lock)
        }
        endTime = System.nanoTime();
        System.out.println("StringBuilder time: " + (endTime - startTime) / 1_000_000 + " ms");
    }
}
