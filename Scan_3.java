package Basics;

import java.util.Scanner;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.util.StringTokenizer;

/*
----------------------------------------------------
 JAVA INPUT CHEATSHEET – SCANNER + INPUTSTREAMREADER
----------------------------------------------------
 SCANNER (Easy but Slow)
    - next(), nextLine(), nextInt(), nextDouble(), nextBoolean()
    - Good for small inputs
    - Bad for competitive programming (slow)

 INPUTSTREAMREADER + BUFFEREDREADER (Fast)
    ✔ readLine() → returns whole line
    ✔ Must parse manually (Integer.parseInt etc.)
    ✔ Very fast → used in CP, HackerRank, TAG tests

 STRINGTOKENIZER (Fast Token Splitting)
    ✔ nextToken() → returns next space-separated value
    ✔ Faster than split()
    ✔ Best for reading many integers quickly

 USEFUL FUNCTIONS:
    - br.readLine() → returns String (can be null)
    - Integer.parseInt(str)
    - Long.parseLong(str)
    - Double.parseDouble(str)
    - String.split(" ")
    - StringTokenizer(st).nextToken()

 ALWAYS REMEMBER:
    - BufferedReader DOES NOT have nextInt() → you must parse yourself
    - InputStreamReader converts bytes → chars
    - Avoid Scanner for large input (slow)
*/

public class Scan_3 {

    public static void main(String[] args) throws Exception {

        // ============================================================
        // 1. SCANNER (Your original section)
        // ============================================================
        System.out.println("----- SCANNER INPUT SECTION -----");

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string (token): ");
        String a = sc.next();
        System.out.println("You entered string: " + a);

        System.out.print("Enter an integer: ");
        int i = sc.nextInt();
        System.out.println("You entered int: " + i);

        System.out.print("Enter a double: ");
        double d = sc.nextDouble();
        System.out.println("You entered double: " + d);

        sc.nextLine(); // clear newline

        System.out.print("Enter a full line: ");
        String s = sc.nextLine();
        System.out.println("You entered line: " + s);

        System.out.print("Enter boolean: ");
        boolean b = sc.nextBoolean();
        System.out.println("You entered boolean: " + b);

        System.out.print("Enter long: ");
        long l = sc.nextLong();
        System.out.println("You entered long: " + l);

        System.out.print("Enter float: ");
        float f = sc.nextFloat();
        System.out.println("You entered float: " + f);

        System.out.println("Scanner object: " + sc.toString());
        sc.close();


        // ============================================================
        // 2. INPUTSTREAMREADER + BUFFEREDREADER (FAST INPUT SECTION)
        // ============================================================
        System.out.println("\n----- INPUTSTREAMREADER + BUFFEREDREADER SECTION -----");

        // Base class: reads bytes → characters
        InputStreamReader isr = new InputStreamReader(System.in);

        // BufferedReader: fast reading of lines
        BufferedReader br = new BufferedReader(isr);

        // --------------------- Read a line ---------------------
        System.out.print("Enter a full line: ");
        String line1 = br.readLine();
        System.out.println("Line read: " + line1);

        // --------------------- Read integer ---------------------
        System.out.print("Enter an integer: ");
        int intVal = Integer.parseInt(br.readLine());
        System.out.println("Parsed integer: " + intVal);

        // --------------------- Read double ---------------------
        System.out.print("Enter a double: ");
        double doubleVal = Double.parseDouble(br.readLine());
        System.out.println("Parsed double: " + doubleVal);

        // --------------------- Read long ---------------------
        System.out.print("Enter a long: ");
        long longVal = Long.parseLong(br.readLine());
        System.out.println("Parsed long: " + longVal);

        // --------------------- Read float ---------------------
        System.out.print("Enter a float: ");
        float floatVal = Float.parseFloat(br.readLine());
        System.out.println("Parsed float: " + floatVal);

        // --------------------- Read boolean ---------------------
        System.out.print("Enter boolean: ");
        boolean boolVal = Boolean.parseBoolean(br.readLine());
        System.out.println("Parsed boolean: " + boolVal);


        // ============================================================
        // 3. FAST TOKEN READING USING STRINGTOKENIZER
        // ============================================================
        System.out.println("\n----- STRINGTOKENIZER (FAST TOKEN INPUT) -----");
        System.out.print("Enter 3 space-separated integers: ");
        StringTokenizer st = new StringTokenizer(br.readLine());

        int x = Integer.parseInt(st.nextToken());
        int y = Integer.parseInt(st.nextToken());
        int z = Integer.parseInt(st.nextToken());

        System.out.println("Tokens: " + x + ", " + y + ", " + z);


        // ============================================================
        // 4. SPLIT() – useful for variable sized input
        // ============================================================
        System.out.println("\n----- SPLIT() METHOD -----");
        System.out.print("Enter numbers separated by space: ");
        String[] parts = br.readLine().split(" ");

        System.out.println("You entered " + parts.length + " tokens:");
        for (String p : parts) {
            System.out.println(p);
        }

        // br.close(); // Optional: closing System.in can cause issues in CP
    }
}
