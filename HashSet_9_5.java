package Basics;

import java.util.HashSet;

public class HashSet_9_5 {
    public static void main(String[] args) {

        /*
        --------------------------------------
        HASHSET – LEETCODE REVISION CHEATSHEET
        --------------------------------------
        ✔ Backed by HashMap (values stored as keys)
        ✔ Stores UNIQUE elements only
        ✔ Average O(1) operations → God-tier DS for LC

        WHEN TO USE HASHSET:
        ---------------------
        ✓ Fast membership checking (contains)
        ✓ Detecting duplicates
        ✓ Sliding window problems
        ✓ Two-sum variations
        ✓ Graph visited-set (BFS/DFS)
        ✓ Unique character/element problems

        DO NOT USE IT FOR:
        -------------------
        ✘ Maintaining order (use LinkedHashSet)
        ✘ Sorted structure (use TreeSet)
        ✘ Index-based access  
        ✘ Frequency counting (use HashMap)

        IMPORTANT TIME COMPLEXITIES:
        ----------------------------
        add(x)        → O(1) avg  
        remove(x)     → O(1) avg  
        contains(x)   → O(1) avg  
        size()        → O(1)
        clear()       → O(n)
        iterate       → O(n)

        INTERNAL NOTES:
        ----------------
        • Allows one null value.
        • Backed by hashing → no ordering guaranteed.
        */


        /* ----------------------------------------------------
         * 1) CREATE + ADD ELEMENTS
         * ---------------------------------------------------- */
        HashSet<Integer> newSet = new HashSet<>();

        newSet.add(1);   // O(1)
        newSet.add(3);   // O(1)
        newSet.add(5);   // O(1)



        /* ----------------------------------------------------
         * 2) CHECK OPERATIONS (Main use-case in LeetCode)
         * ---------------------------------------------------- */
        newSet.contains(5);   // O(1)
        newSet.size();        // O(1)
        newSet.isEmpty();     // O(1)



        /* ----------------------------------------------------
         * 3) REMOVE OPERATIONS
         * ---------------------------------------------------- */
        newSet.remove(3);     // O(1) avg
        newSet.clear();       // O(n)



        /* ----------------------------------------------------
         * 4) ITERATION (Common in set-based sliding windows)
         * ---------------------------------------------------- */
        newSet.forEach(System.out::println);  // O(n)
    }
}
