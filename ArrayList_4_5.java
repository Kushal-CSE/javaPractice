package Basics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class ArrayList_4_5 {

    /*
        ----------------------------------------
        ARRAYLIST — LEETCODE / CP REVISION NOTES
        ----------------------------------------

        ✔ Dynamic array → automatic resizing
        ✔ Best for:
            - Fast random access (O(1))
            - Problems needing resizable arrays
            - Storing results, intermediate values

        COMPLEXITIES:
        ----------------------------------------
        Access (get)            → O(1)
        Update (set)            → O(1)
        Search (contains)       → O(n)
        Insert at end (add)     → Amortized O(1)
        Insert/remove mid       → O(n)
        removeIf / removeAll    → O(n)

        WHEN TO USE ARRAYLIST IN LEETCODE:
        ----------------------------------------
        - Storing outputs of questions
        - Maintaining dynamic arrays
        - Building prefix lists or result lists
    */

    public static void main(String[] args) {

        // ============================================
        // 1. BASIC CREATION + ADDING ELEMENTS
        // ============================================
        ArrayList<String> colors = new ArrayList<>();
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");

        // Printing with for-each loop
        for (String color : colors) {
            System.out.println(color);
        }



        // ============================================
        // 2. ARRAYLIST WITH INTEGERS
        // ============================================
        ArrayList<Integer> list2 = new ArrayList<>();

        list2.add(5);
        list2.add(10);

        list2.clear();  // Removes all elements

        // Add multiple values at once
        list2.addAll(Arrays.asList(10, 20, 30, 40, 50));

        System.out.println(list2);



        // ============================================
        // 3. ACCESS, SEARCH, CHECK
        // ============================================
        list2.contains(2);   // O(n)
        list2.get(3);        // O(1)
        list2.isEmpty();     // O(1)
        list2.indexOf(30);   // First occurrence
        list2.lastIndexOf(10);



        // ============================================
        // 4. ITERATOR USAGE
        // ============================================
        Iterator<Integer> iterator = list2.iterator();
        iterator.forEachRemaining(i -> System.out.println(i));



        // ============================================
        // 5. REMOVAL OPERATIONS
        // ============================================
        colors.remove("Green");       // Remove by value
        list2.remove(2);              // Remove by index
        list2.removeAll(Arrays.asList(10, 20));  // Remove multiple values
        list2.removeIf(i -> i % 2 == 1);         // Remove based on condition



        // ============================================
        // 6. UPDATE OPERATIONS
        // ============================================
        list2.set(0, 100);   // Replace element at index 0
        list2.size();        // Get size



        // ============================================
        // 7. CONVERSION TO ARRAY
        // ============================================
        Integer[] array = list2.toArray(new Integer[0]);
        System.out.println(Arrays.toString(array));



        // Final output
        System.out.println(list2);
    }
}
