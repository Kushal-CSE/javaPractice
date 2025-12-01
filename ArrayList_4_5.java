package src.Basics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class ArrayList_4_5 {
    public static void main(String[] args) {

        // Create an ArrayList of Strings
        ArrayList<String> colors = new ArrayList<>();

        // Add elements to the ArrayList
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");

        // Print each color using a for-each loop
        for (String color : colors) {
            System.out.println(color);
        }


        // Create an ArrayList of Integers
        ArrayList<Integer> list2 = new ArrayList<>();

        // Add elements to the list
        list2.add(5);
        list2.add(10);

        // Remove all elements from the list
        list2.clear();

        // Add multiple elements at once using Arrays.asList()
        list2.addAll(Arrays.asList(10, 20, 30, 40, 50));

        // Print the list
        System.out.println(list2);

        // Check if the list contains the number 2
        list2.contains(2);

        // Get the element at index 3
        list2.get(3);

        // Check if the list is empty
        list2.isEmpty();

        // Create an iterator to iterate through the list
        Iterator<Integer> iterator = list2.iterator();

        // Print elements using Iterator forEachRemaining()
        iterator.forEachRemaining(i -> System.out.println(i));

        // Find the first index of the value 30
        list2.indexOf(30);

        // Find the last index of the value 10
        list2.lastIndexOf(10);

        // Remove the element "Green" from the colors list
        colors.remove("Green");

        // Remove the element at index 2 from list2
        list2.remove(2);

        // Remove all occurrences of 10 and 20 from list2
        list2.removeAll(Arrays.asList(10, 20));

        // Remove elements that satisfy a condition (remove odd numbers)
        list2.removeIf(i -> i % 2 == 1);

        // Replace the element at index 0 with 100
        list2.set(0, 100);

        // Get the size of the list
        list2.size();

        // Convert ArrayList to an Integer array
        Integer[] array = list2.toArray(new Integer[0]);

        // Print the array
        System.out.println(Arrays.toString(array));

        // Print the final contents of list2
        System.out.println(list2);
    }
}
