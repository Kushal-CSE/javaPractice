package Basics;

/*
--------------------------------------
TYPE CASTING & UNICODE – REVISION
--------------------------------------
✔ Type Casting = converting one data type to another
✔ Two types:
    - Widening (automatic, implicit)  → byte → short → int → long → float → double
    - Narrowing (manual, explicit)   → double → float → long → int → short → byte
✔ char can be cast to int (ASCII/Unicode value) and vice versa
✔ Useful in problems involving ASCII math, character shifts, and encoding
*/

public class Type_Cast_20 {
    public static void main(String[] args) {

        // --------------------- Unicode characters ---------------------
        char letterA = '\u0041';  // Unicode for 'A'
        char letterSmallA = '\u0061'; // Unicode for 'a'
        char letterB = 'B';       // Direct char assignment

        // --------------------- Type casting & arithmetic ----------------
        int difference = letterA - letterSmallA; // char → int automatically
        char letterC = (char) (letterB + difference); // int → char (explicit cast)
        char letterSmallC = (char) (letterC + 32);   // ASCII offset for lowercase

        // --------------------- Print results ---------------------------
        System.out.println("Manipulated Unicode Characters:");
        System.out.println("letterA: " + letterA + ", letterSmallA: " + letterSmallA);
        System.out.println("Difference between A and a: " + difference);
        System.out.println("Calculated Letter C: " + letterC);
        System.out.println("Calculated Letter c: " + letterSmallC);

        // --------------------- Additional Type Casting Examples ----------------
        int num = 65;
        char charFromInt = (char) num;    // int → char
        int intFromChar = letterB;        // char → int (implicit)
        double d = 10.5;
        int narrowed = (int) d;           // double → int (explicit narrowing)

        System.out.println("\nAdditional Casting Examples:");
        System.out.println("Char from int 65: " + charFromInt);
        System.out.println("Int from char 'B': " + intFromChar);
        System.out.println("Double 10.5 cast to int: " + narrowed);

        // --------------------- Summary ----------------
        /*
            Widening (Implicit): byte → short → int → long → float → double
            Narrowing (Explicit): double → float → long → int → short → byte
            char ↔ int for ASCII/Unicode conversions
        */
    }
}
