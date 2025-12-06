package Basics;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/*
--------------------------------------
PRINTING & FORMATTING IN JAVA – CHEATSHEET
--------------------------------------
✔ System.out.print()      → prints without newline
✔ System.out.println()    → prints with newline
✔ System.out.printf()     → formatted output
✔ System.out.format()     → same as printf
✔ String.format()         → create formatted strings
✔ ANSI escape codes       → color output (red, green, etc.)
✔ PrintWriter / Files     → write output to files
*/

public class Print_2 {

    // ANSI escape codes for colored output
    public static final String RED = "\u001B[31m";      // Red text
    public static final String GREEN = "\u001B[32m";    // Green text
    public static final String RESET = "\u001B[0m";     // Reset color

    public static void main(String[] args) throws IOException {

        //----------------------- Basic print statements -----------------------
        System.out.print("Hello ");       // No newline
        System.out.print("World");        // Same line
        System.out.println("!");          // Newline

        //----------------------- Formatted output -----------------------
        System.out.printf("Value of pi: %.2f\n", Math.PI);              // Float 2 decimals
        System.out.printf("Integer: %d, String: %s\n", 42, "Java");     // Integer + String
        System.out.format("Hex: %x, Octal: %o\n", 255, 255);            // Hex & Octal
        System.out.printf("Left aligned: %-10s End\n", "Test");         // Left-align string
        System.out.printf("Padded number: %05d\n", 7);                  // Zero-padded integer
        System.out.printf("Percentage: %.2f%%\n", 99.99);               // Print % using %%
        System.out.printf("Scientific: %.2e\n", 12345.6789);            // Scientific notation
        System.out.printf("Character: %c\n", 'A');                      // Character
        System.out.printf("Boolean: %b\n", true);                       // Boolean
        System.out.printf("Multiple values: %d, %s, %.1f\n", 10, "Test", 3.14); // Mix types
        System.out.printf("Width specified: %10s End\n", "Align");      // Right-align string

        //----------------------- Creating formatted string -----------------------
        String s = String.format("Pi approx: %.3f", Math.PI);
        System.out.println(s);

        //----------------------- Custom object printing -----------------------
        System.out.println(new Student());  // Calls Student.toString()

        //----------------------- Colored text -----------------------
        System.out.println(RED + "Error!" + RESET);    // Red text
        System.out.println(GREEN + "Success!" + RESET); // Green text

        //----------------------- Iterating collections -----------------------
        List<Integer> nums = List.of(1, 2, 3);
        nums.forEach(System.out::println);

        //----------------------- File output -----------------------
        PrintWriter pw = new PrintWriter("output.txt");  // Write to file
        pw.println("Hello File!");
        pw.close();

        Files.writeString(Path.of("log.txt"), "Logging..."); // Another way to write to file
    }
}

//----------------------- Student class example -----------------------
class Student {
    String name = "Kushal";
    int age = 21;

    @Override
    public String toString() {
        return "Student(name=" + name + ", age=" + age + ")"; // Custom object printing
    }
}
