package Basics;

import java.util.Arrays;

public class Array_5 {

    /*
        --------------------------------------
        ARRAYS — LEETCODE / CP REVISION NOTES
        --------------------------------------

        ✔ Fixed-size, contiguous memory → O(1) access
        ✔ Best for:
            - Prefix sums
            - Sliding window
            - DP tables
            - Sorting problems
            - Simple lists of numbers

        IMPORTANT COMPLEXITIES:
        ------------------------
        Access       → O(1)
        Update       → O(1)
        Traversal    → O(n)
        Sorting      → O(n log n)

        Arrays class utilities (MOST IMPORTANT):
        ----------------------------------------
        Arrays.sort(arr)               → Sorting
        Arrays.equals(a, b)            → Compare 1D arrays
        Arrays.deepEquals(a, b)        → Compare 2D arrays
        Arrays.fill(arr, val)          → Fast initialization
        Arrays.copyOf(arr, n)          → Copy full or partial
        Arrays.copyOfRange(arr, a, b)  → Subarray
        Arrays.toString(arr)           → Print arrays easily
        Arrays.stream(arr)             → Functional operations (sum, max...)
    */

    public static void main(String[] args) {

        // ============================================
        // 1. BASIC ARRAY CREATION + SUM
        // ============================================
        double[] myList = new double[10];
        double total = 0;

        for (int i = 0; i < myList.length; i++) {
            total += myList[i];    // Summing elements
        }

        System.out.println("Total is " + total);



        // ============================================
        // 2. PASSING ARRAY TO METHOD
        // ============================================
        printArray(new int[]{1, 2, 3, 4, 5});



        // ============================================
        // 3. ARRAY CREATION SHORTCUTS
        // ============================================
        int[] anotherArray = {6, 7, 8, 9, 10};
        int[] c = {1, 2, 3, 4, 5};
        int[] yetAnotherArray = {6, 7, 8, 9, 10};

        // 2D array creation
        int[][] multiDArray = {
            new int[]{1, 2, 3, 4, 5},
            yetAnotherArray
        };



        // ============================================
        // 4. ARRAY COMPARISON
        // ============================================
        System.out.println(Arrays.equals(anotherArray, yetAnotherArray));      // 1D comparison
        System.out.println(Arrays.deepEquals(
                new int[][]{anotherArray, yetAnotherArray},
                multiDArray
        )); // 2D comparison



        // ============================================
        // 5. SORTING + FILL
        // ============================================
        Arrays.sort(anotherArray);          // Sort
        Arrays.fill(yetAnotherArray, 0);    // Fill with 0

        System.out.println(Arrays.toString(anotherArray)); // Print array



        // ============================================
        // 6. COPYING ARRAYS
        // ============================================
        int[] a = Arrays.copyOf(anotherArray, anotherArray.length); // Full copy
        int[] b = Arrays.copyOfRange(anotherArray, 1, 4);            // Subarray copy

        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(b));



        // ============================================
        // 7. HASHCODE + MISMATCH
        // ============================================
        System.out.println(Arrays.deepHashCode(multiDArray)); // Hash for nested arrays
        System.out.println(Arrays.mismatch(anotherArray, c));  // First index where arrays differ



        // ============================================
        // 8. STREAM PROCESSING
        // ============================================
        Arrays.stream(anotherArray).forEach(e -> System.out.print(e + " "));
    }


    // ==========================================================
    // METHOD: PRINT ARRAY ELEMENTS (USED ABOVE)
    // ==========================================================
    public static void printArray(int[] array) {
        for (int value : array) {
            System.out.print(value + " ");
        }
    }
}
