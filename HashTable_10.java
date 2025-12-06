package Basics;

import java.util.Enumeration;
import java.util.Hashtable;

public class HashTable_10 {
    public static void main(String[] args) {

        /*
        --------------------------------------
        HASHTABLE – LEETCODE REVISION CHEATSHEET
        --------------------------------------
        ✔ Legacy synchronized key-value store
        ✔ Similar to HashMap, but thread-safe (synchronized)
        ✔ Keys and values cannot be null

        WHEN TO USE HASHTABLE:
        ----------------------
        ✓ Legacy multithreaded code (rare in modern CP)
        ✓ Synchronized access needed
        ✓ Key-value mapping like HashMap

        DO NOT USE IT FOR:
        ------------------
        ✘ Modern single-threaded code → use HashMap instead
        ✘ Null keys or values
        ✘ High-performance scenarios where synchronization is overhead

        IMPORTANT TIME COMPLEXITIES:
        ----------------------------
        put(k, v)           → O(1) avg
        get(k)              → O(1) avg
        getOrDefault(k, val)→ O(1) avg
        containsKey(k)      → O(1) avg
        containsValue(v)    → O(n)
        remove(k)           → O(1) avg
        size()              → O(1)
        iteration (elements/enumeration) → O(n)
    */


        /* ----------------------------------------------------
         * 1) CREATE + INSERT
         * ---------------------------------------------------- */
        Hashtable<Integer, String> hashtable = new Hashtable<>();
        hashtable.put(1, "Apple");   // O(1)
        hashtable.put(2, "Banana");
        hashtable.put(3, "Cherry");



        /* ----------------------------------------------------
         * 2) CHECK OPERATIONS
         * ---------------------------------------------------- */
        hashtable.contains(2);             // O(n), checks for value (legacy)
        hashtable.containsValue("Banana"); // O(n)
        hashtable.contains(3);             
        hashtable.containsValue("Grapes"); // false



        /* ----------------------------------------------------
         * 3) PRINT TABLE
         * ---------------------------------------------------- */
        System.out.println("Hashtable: " + hashtable);



        /* ----------------------------------------------------
         * 4) ENUMERATION (Iterate through values)
         * ---------------------------------------------------- */
        Enumeration<String> enumeration = hashtable.elements(); // O(n)
        while (enumeration.hasMoreElements()) {
            System.out.println(enumeration.nextElement());
        }



        /* ----------------------------------------------------
         * 5) GET OPERATIONS
         * ---------------------------------------------------- */
        hashtable.get(1);                   // O(1)
        hashtable.getOrDefault(9, "Song"); // O(1), returns default if key missing
        hashtable.isEmpty();                // O(1)
    }
}
