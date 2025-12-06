package Basics;

/*
--------------------------------------
STRINGS – LEETCODE REVISION
--------------------------------------
✔ Strings in Java are immutable.
✔ Use StringBuilder/StringBuffer for mutable strings.
✔ Common operations for LeetCode:

1) Creation & Access
2) Length & Char Access
3) Comparison
4) Concatenation
5) Searching & Substrings
6) Case Manipulation
7) Trimming & Replacing
8) Splitting & Joining
9) Conversion between types
10) Useful for Palindrome, Substring, Anagram, Sliding Window problems
--------------------------------------
BUILDING & RUNNING:
--------------------------------------
1) Compile: javac Strings_19.java
2) Run:     java Basics.Strings_19
3) IDE:     Any IDE auto-build & run
--------------------------------------
*/

import java.util.Arrays;

public class Strings_19 {
    public static void main(String[] args) {

        // --------------------- 1) Creation ---------------------
        String str1 = "Hello";
        String str2 = new String("World");
        char[] chars = {'J', 'a', 'v', 'a'};
        String str3 = new String(chars);
        System.out.println("str1: " + str1 + ", str2: " + str2 + ", str3: " + str3);

        // --------------------- 2) Length & Char Access ---------------------
        System.out.println("Length of str1: " + str1.length());
        System.out.println("First char of str2: " + str2.charAt(0));
        System.out.println("Last char of str3: " + str3.charAt(str3.length() - 1));

        // --------------------- 3) Comparison ---------------------
        System.out.println("str1 equals str2? " + str1.equals(str2));
        System.out.println("str1 equalsIgnoreCase 'hello'? " + str1.equalsIgnoreCase("hello"));
        System.out.println("str1 compareTo str2: " + str1.compareTo(str2)); // lexicographical

        // --------------------- 4) Concatenation ---------------------
        String concat = str1 + " " + str2;
        System.out.println("Concatenated: " + concat);
        concat = str1.concat(" ").concat(str2);
        System.out.println("Concatenated using concat(): " + concat);

        // --------------------- 5) Searching & Substrings ---------------------
        System.out.println("str1 contains 'll'? " + str1.contains("ll"));
        System.out.println("Index of 'l' in str1: " + str1.indexOf('l'));
        System.out.println("Last index of 'l' in str1: " + str1.lastIndexOf('l'));
        System.out.println("Substring str1(1,4): " + str1.substring(1, 4)); // end exclusive

        // --------------------- 6) Case Manipulation ---------------------
        System.out.println("str1 toUpperCase: " + str1.toUpperCase());
        System.out.println("str2 toLowerCase: " + str2.toLowerCase());

        // --------------------- 7) Trimming & Replacing ---------------------
        String str4 = "   padded string   ";
        System.out.println("Trimmed: '" + str4.trim() + "'");
        System.out.println("Replace 'l' with 'L': " + str1.replace('l', 'L'));
        System.out.println("Replace 'll' with 'LL': " + str1.replace("ll", "LL"));

        // --------------------- 8) Splitting & Joining ---------------------
        String csv = "apple,banana,cherry";
        String[] fruits = csv.split(",");
        System.out.println("Split array: " + Arrays.toString(fruits));
        String joined = String.join(" | ", fruits);
        System.out.println("Joined string: " + joined);

        // --------------------- 9) Conversion ---------------------
        int num = 123;
        String numStr = String.valueOf(num); // int to String
        int parsed = Integer.parseInt(numStr); // String to int
        double dnum = Double.parseDouble("12.34");
        System.out.println("numStr: " + numStr + ", parsed int: " + parsed + ", parsed double: " + dnum);

        // --------------------- 10) StringBuilder (mutable) ---------------------
        StringBuilder sb = new StringBuilder("Mutable");
        sb.append(" String");
        System.out.println("After append: " + sb);
        sb.insert(0, "My ");
        System.out.println("After insert: " + sb);
        sb.delete(0, 3);
        System.out.println("After delete(0,3): " + sb);
        sb.reverse();
        System.out.println("After reverse: " + sb);

        // --------------------- 11) Palindrome Check ---------------------
        String palindrome = "racecar";
        boolean isPalindrome = palindrome.equals(new StringBuilder(palindrome).reverse().toString());
        System.out.println("Is '" + palindrome + "' palindrome? " + isPalindrome);

        // --------------------- 12) Unicode Example ---------------------
        char unicodeChar = '\u0041'; // 'A'
        System.out.println("Stored Unicode Character: " + unicodeChar);

        // --------------------- LEETCODE INSIGHTS ---------------------
        /*
         * Strings are immutable → frequent concatenation in loops → use StringBuilder
         * Common operations for LeetCode:
         * - Sliding window (substring, charAt)
         * - HashMap for frequency counting
         * - Sorting strings (char array → sort)
         * - Palindrome checking (reverse or two-pointer)
         * - Anagrams (sort or count)
         */
    }
}
