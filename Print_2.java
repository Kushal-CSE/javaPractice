package src.Basics;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Print_2 {
    public static final String RED = "\u001B[31m";      // ANSI code for red text
    public static final String GREEN = "\u001B[32m";    // ANSI code for green text
    public static final String RESET = "\u001B[0m";     // Reset color

    public static void main(String[] args) throws IOException {

        System.out.print("Hello ");                     // Print without newline
        System.out.print("World");                      // Continue same line
        System.out.println("!");                        // Print and move to new line

        System.out.printf("Value of pi: %.2f\n", Math.PI);               // Format float to 2 decimals
        System.out.printf("Integer: %d, String: %s\n", 42, "Java");      // Print integer + string
        System.out.format("Hex: %x, Octal: %o\n", 255, 255);             // Hex and octal formatting
        System.out.println("Formatted output complete.");                // Normal println

        System.out.printf("Left aligned: %-10s End\n", "Test");          // Left-align in width 10
        System.out.printf("Padded number: %05d\n", 7);                   // Pad number with zeros
        System.out.printf("Percentage: %.2f%%\n", 99.99);                // Print % using %% escape

        System.out.println("All print statements executed.");            // Regular println

        System.out.printf("Scientific: %.2e\n", 12345.6789);             // Scientific notation
        System.out.printf("Character: %c\n", 'A');                       // Print character
        System.out.printf("Boolean: %b\n", true);                        // Print boolean
        System.out.println("Demonstration of various print methods finished."); // Normal println

        System.out.printf("Multiple values: %d, %s, %.1f\n", 10, "Test", 3.14); // Mix types
        System.out.println("End of Print_2 examples.");                  // Normal println

        System.out.printf("Width specified: %10s End\n", "Align");       // Right-align in width 10

        String s = String.format("Pi approx: %.3f", Math.PI);            // Create formatted string
        System.out.println(s);                                           // Print formatted string

        System.out.println(new Student());                               // Prints Student.toString()

        System.out.println(RED + "Error!" + RESET);                      // Print red text
        System.out.println(GREEN + "Success!" + RESET);                  // Print green text

        List<Integer> nums = List.of(1, 2, 3);
        nums.forEach(System.out::println);                               // Print each list item

        PrintWriter pw = new PrintWriter("output.txt");                  // Create file writer
        pw.println("Hello File!");                                       // Write to file
        pw.close();                                                      // Close writer

        Files.writeString(Path.of("log.txt"), "Logging...");             // Write text directly to file
    }
}

class Student {
    String name = "Kushal";
    int age = 21;

    public String toString() {
        return "Student(name=" + name + ", age=" + age + ")";           // Custom object print
    }
}
