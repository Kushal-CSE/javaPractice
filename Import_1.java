package Basics;

import java.util.Random;

// Custom imports (from your other packages)
import TCS.Horse;
import TCS_Qs.Haunt;

public class Import_1 {

    /*
        -----------------------------
        IMPORTS — REVISION NOTES
        -----------------------------
        ✔ Import lets you access classes from other packages.
        ✔ Required when:
            - Class is NOT in the same package.
            - Class is not in java.lang (String, Math, etc.)

        IMPORT PATTERNS:
        -----------------
        import package.ClassName;      // Single class import
        import package.*;              // All classes in package

        LeetCode / CP relevance:
        -------------------------
        In CP + LeetCode, you generally use:
        - java.util.* (ArrayList, LinkedList, HashMap, HashSet, Random)
        - java.io.* (fast I/O occasionally)
        - No custom packages (online judges do not allow multiple packages)
    */

    public static void main(String[] args) {

        // ============================================
        // 1. USING A CUSTOM CLASS (Horse)
        // ============================================
        Horse h = new Horse();
        h.greet();   // Calls method from TCS.Horse



        // ============================================
        // 2. USING ANOTHER CUSTOM CLASS (Haunt)
        // ============================================
        Haunt ha = new Haunt();
        ha.spooky(); // Calls method from TCS_Qs.Haunt



        // ============================================
        // 3. USING BUILT-IN JAVA CLASS (Random)
        // ============================================
        Random rand = new Random();
        System.out.println(rand.nextInt());  
        // nextInt() = random integer (positive or negative)
    }
}
