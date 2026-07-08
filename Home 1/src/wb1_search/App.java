package wb1_search;

import java.util.HashMap;

public class App {
    public static void main(String[] args) {
        Searching searching = new Searching();
        int n = 20000; // Size of our dataset
        int[] data = new int[n];
        HashMap<Integer, String> map = new HashMap<>();

        // Prepare data
        for (int i = 0; i < n; i++) {
            data[i] = i; // Sorted for binary search
            map.put(i, "Value " + i);
        }
        
        int target = n - 1; // Worst-case scenario (at the end)

        System.out.println("--- Benchmarking for n = " + n + " ---");

        // 1. Test O(1) - HashMap
        long start = System.nanoTime();
        searching.getDirect(map, target);
        printResult("O(1) HashMap", start);

        // 2. Test O(log n) - Binary Search
        start = System.nanoTime();
        searching.binarySearch(data, target);
        printResult("O(log n) Binary Search", start);

        // 3. Test O(n) - Linear Search
        start = System.nanoTime();
        searching.linearSearch(data, target);
        printResult("O(n) Linear Search", start);

        // 4. Test O(n log n) - Sorting
        // We use a shuffled copy so we actually have to sort it
        int[] shuffleData = data.clone();
        start = System.nanoTime();
        searching.sortAndSearch(shuffleData);
        printResult("O(n log n) Sort", start);

        // 5. Test O(n^2) - Find Duplicates
        // WARNING: If n is > 50,000, this will be very slow
        start = System.nanoTime();
        searching.findDuplicates(data);
        printResult("O(n^2) Find Duplicates", start);
    }

    private static void printResult(String label, long startTime) {
        long duration = System.nanoTime() - startTime;
        // Converting nanoseconds to milliseconds for readability
        double ms = duration / 1_000_000.0;
        System.out.printf("%-25s : %.4f ms%n", label, ms);
    }
}