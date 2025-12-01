package src.Basics;
import java.util.*;

public class Heap_11 {
    public static void main(String[] args) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.add(5);
        minHeap.add(1);
        minHeap.add(3);
        minHeap.add(4);
        minHeap.add(2);
        minHeap.add(8);
        minHeap.add(7);
        minHeap.add(6);
        System.out.println("Min-Heap: " + minHeap);
        minHeap.poll();
        System.out.println("After removing top element: " + minHeap);
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        maxHeap.add(5);
        maxHeap.add(1);
        maxHeap.add(3);
        System.out.println("Max-Heap: " + maxHeap);
        maxHeap.poll();
        System.out.println("After removing top element: " + maxHeap);
    }
}
