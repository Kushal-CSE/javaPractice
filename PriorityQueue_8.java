package Basics;

import java.util.PriorityQueue;

/*
--------------------------------------
PRIORITYQUEUE – LEETCODE REVISION
--------------------------------------
✔ Java PriorityQueue → Min-Heap by default
✔ Good for problems needing quick min retrieval
✔ Operations like add(), poll(), peek() are O(log n) or O(1) for peek
✔ Head element = smallest element (for min-heap)

WHEN TO USE:
-------------
✓ Top-K problems (K smallest/largest)
✓ Sliding window minimum/maximum
✓ Merge K sorted lists/arrays
✓ Dijkstra's / Prim's algorithms

DO NOT USE:
-------------
✘ Random access by index
✘ Full sorting (use Arrays.sort or Collections.sort)
✘ Frequent arbitrary deletions (O(n))
*/

public class PriorityQueue_8 {
    public static void main(String[] args) {

        /* --------------------- 1) Create and insert --------------------- */
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(5);   // O(log n)
        pq.add(1);   // O(log n)
        pq.add(3);   // O(log n)
        System.out.println("PriorityQueue: " + pq);

        /* --------------------- 2) Remove elements ---------------------- */
        pq.poll();   // Removes head (smallest) → O(log n)
        System.out.println("After poll: " + pq);

        /* --------------------- 3) Access head element ------------------ */
        int head = pq.peek();  // Returns smallest element without removing → O(1)
        System.out.println("Head element: " + head);

        /* --------------------- 4) Check empty & size ------------------- */
        boolean isEmpty = pq.isEmpty(); // O(1)
        System.out.println("Is PriorityQueue empty? " + isEmpty);

        int size = pq.size();           // O(1)
        System.out.println("PriorityQueue size: " + size);
    }
}
