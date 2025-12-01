package src.Basics;
import java.util.HashSet;

public class HashSet_9_5 {
    public static void main(String[] args) {

        // Create a new HashSet of integers
        HashSet<Integer> newSet = new HashSet<>();

        // Add elements to the set
        newSet.add(1);
        newSet.add(3);
        newSet.add(5);

        // Check if the set contains the value 5
        newSet.contains(5);

        // Remove the element 3 from the set
        newSet.remove(3);

        // Get the number of elements in the set
        newSet.size();

        // Remove all elements from the set
        newSet.clear();

        // Check if the set is empty
        newSet.isEmpty();

        // Print each element in the set (will print nothing since it's cleared)
        newSet.forEach(System.out::println);
    }
}
