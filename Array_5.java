package src.Basics;
import java.util.Arrays;

public class Array_5 {
    public static void main(String[] args) {
        double[] myList = new double[10];
        double total = 0;
        for (int i = 0; i < myList.length; i++) {
            total += myList[i];
        }
        System.out.println("Total is " + total);    
        printArray(new int[]{1,2,3,4,5} );
        int[] anotherArray = {6,7,8,9,10};
        int[] c = {1,2,3,4,5};
        int[] yetAnotherArray = {6,7,8,9,10};
        int[][] multiDArray = new int[][] {new int[]{1,2,3,4,5}, yetAnotherArray};
        System.out.println(Arrays.equals(anotherArray, yetAnotherArray));
        System.out.println(Arrays.deepEquals(new int[][] {anotherArray, yetAnotherArray},multiDArray));
        Arrays.sort(anotherArray);
        Arrays.fill(yetAnotherArray, 0);
        System.out.println(Arrays.toString(anotherArray));

        Arrays.compare(anotherArray, yetAnotherArray);
        int[] a = Arrays.copyOf(anotherArray, anotherArray.length);
        int[] b = Arrays.copyOfRange(anotherArray, 1, 4);
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(b));

        System.out.println(Arrays.deepHashCode(multiDArray));
        System.out.println(Arrays.mismatch(anotherArray, c));

        Arrays.stream(anotherArray).forEach(e -> System.out.print(e + " "));

    }

    // Method to print array elements
    public static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
    }
}
