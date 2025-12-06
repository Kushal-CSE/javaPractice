package Basics;

import java.util.Collections;
import java.util.PriorityQueue;

public class Heap_11 {
    public static void main(String[] args) {

        /*
        --------------------------------------
        HEAP / PRIORITYQUEUE – LEETCODE REVISION
        --------------------------------------
        ✔ Java PriorityQueue → Min-Heap by default
        ✔ Max-Heap requires Collections.reverseOrder()
        ✔ Implements a heap (binary heap internally)
        ✔ Good for problems needing quick min/max retrieval

        WHEN TO USE HEAP:
        -----------------
        ✓ Top-K problems (K largest/smallest)
        ✓ Merge K sorted arrays
        ✓ Sliding window median
        ✓ Dijkstra's / Prim's algorithms
        ✓ Dynamic median / priority tasks

        DO NOT USE HEAP FOR:
        -------------------
        ✘ Random access by index
        ✘ Full sorting (O(n log n) sort may be better)
        ✘ Frequent arbitrary deletions (O(n))

        IMPORTANT TIME COMPLEXITIES:
        ----------------------------
        add(e) / offer(e)   → O(log n)
        poll() / remove()   → O(log n)
        peek() / element()  → O(1)
        size()              → O(1)
        contains(e)         → O(n)
    */


        /* ----------------------------------------------------
         * 1) MIN-HEAP (default)
         * ---------------------------------------------------- */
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

        minHeap.poll();  // Removes smallest element, O(log n)
        System.out.println("After removing top element: " + minHeap);



        /* ----------------------------------------------------
         * 2) MAX-HEAP (using reverse order)
         * ---------------------------------------------------- */
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        maxHeap.add(5);
        maxHeap.add(1);
        maxHeap.add(3);

        System.out.println("Max-Heap: " + maxHeap);

        maxHeap.poll();  // Removes largest element, O(log n)
        System.out.println("After removing top element: " + maxHeap);
    }
}
