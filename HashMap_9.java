package Basics;

import java.util.HashMap;

public class HashMap_9 {
    public static void main(String[] args) {

        /*
        --------------------------------------
        HASHMAP – LEETCODE REVISION CHEATSHEET
        --------------------------------------
        ✔ Key-value pairs, backed by hashing
        ✔ Fast insert, delete, search → avg O(1)

        WHEN TO USE HASHMAP:
        ---------------------
        ✓ Count frequencies (numbers, chars, strings)
        ✓ Quick lookup by key
        ✓ Track indices (two-sum problems)
        ✓ Implement memoization / DP cache
        ✓ Grouping problems (hash by category)

        DO NOT USE HASHMAP FOR:
        ------------------------
        ✘ Ordered keys (use TreeMap)
        ✘ Frequent sorting
        ✘ Index-based access

        IMPORTANT TIME COMPLEXITIES:
        ----------------------------
        put(k, v)           → O(1) avg
        get(k)              → O(1) avg
        getOrDefault(k, val)→ O(1) avg
        remove(k)           → O(1) avg
        containsKey(k)      → O(1) avg
        containsValue(v)    → O(n)
        size()              → O(1)
        clear()             → O(n)
        iteration           → O(n)
    */


        /* ----------------------------------------------------
         * 1) CREATE + INSERT
         * ---------------------------------------------------- */
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(1, 100);  // O(1)
        map.put(2, 200);
        map.put(3, 300);

        System.out.println("Initial HashMap: " + map);



        /* ----------------------------------------------------
         * 2) REMOVE OPERATIONS
         * ---------------------------------------------------- */
        map.remove(2);   // Remove key 2, O(1)
        System.out.println("After removing key 2: " + map);

        map.clear();     // Clear entire map, O(n)



        /* ----------------------------------------------------
         * 3) INSERT AGAIN (for further operations)
         * ---------------------------------------------------- */
        map.put(1, 111);
        map.put(2, 222);



        /* ----------------------------------------------------
         * 4) CHECK OPERATIONS
         * ---------------------------------------------------- */
        map.containsKey(1);        // O(1)
        map.containsValue(111);    // O(n)
        map.isEmpty();             // O(1)
        map.size();                // O(1)



        /* ----------------------------------------------------
         * 5) GET OPERATIONS
         * ---------------------------------------------------- */
        map.get(1);                // O(1)
        map.getOrDefault(1, 0);    // O(1), returns default if key missing



        /* ----------------------------------------------------
         * 6) UPDATE OPERATIONS
         * ---------------------------------------------------- */
        map.put(1, 10);            // Overwrites existing value, O(1)
        map.replace(1, 1000);      // Replaces if key exists, O(1)
        map.putIfAbsent(3, 3000);  // Inserts only if key absent, O(1)



        /* ----------------------------------------------------
         * 7) VIEW OPERATIONS (iteration / keys / values)
         * ---------------------------------------------------- */
        map.keySet();    // Returns all keys, O(n)
        map.values();    // Returns all values, O(n)
        map.entrySet();  // Returns key-value entries, O(n)



        /* ----------------------------------------------------
         * 8) FINAL OUTPUT
         * ---------------------------------------------------- */
        System.out.println("Final HashMap: " + map);
    }
}
