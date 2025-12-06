package Basics;

import java.util.LinkedList;
public class LinkedList_6 {
    /*
        ------------------------------
        LINKEDLIST – LEETCODE REVISION
        ------------------------------
        ✔ Doubly-linked list (each node has prev + next)
        ✔ Great for queue/stack/deque problems
        ✔ All middle operations are O(n)
        ✔ add/remove at ends = O(1)

        WHEN TO USE LINKEDLIST IN INTERVIEWS:
        --------------------------------------
        ✓ When you need a Queue (BFS)
        ✓ When you need a Deque (sliding window, monotonic queue)
        ✓ When you need a Stack (but ArrayDeque is better)
        ✓ When you need frequent add/remove at beginning

        DO NOT USE IT FOR:
        -------------------
        ✘ Random access (list.get(i) is O(n))
        ✘ Sorting (use ArrayList)
        ✘ Heavy index-based operations
        ----------------------------------------
        LINKEDLIST – LEETCODE REVISION CHEATSHEET
        ----------------------------------------

        ✔ Doubly Linked List → O(1) add/remove at ends  
        ✔ Perfect for:
            - BFS Queue
            - Deque (Sliding Window)
            - Stack operations
        ✘ Avoid for:
            - Random access (get(i) → O(n))
            - Frequent index-based operations
            
        IMPORTANT COMPLEXITIES:
        ------------------------
        addFirst(), addLast()      → O(1)
        removeFirst(), removeLast()→ O(1)
        offer(), poll(), peek()    → O(1)
        push(), pop()              → O(1)

        get(i), contains(), indexOf() → O(n)
    */

    public static void main(String[] args) {

        // ============================================
        // 1. CREATE & BASIC INSERTIONS (O(1))
        // ============================================
        LinkedList<Integer> list = new LinkedList<>();
        list.add(10);        // Add at end
        list.addFirst(5);    // Add at front
        list.addLast(20);    // Add at end

        System.out.println("Initial: " + list);



        // ============================================
        // 2. QUEUE OPERATIONS (Used in BFS) — O(1)
        // ============================================
        list.offer(30);      // Add at tail
        list.offerFirst(1);  // Add at head
        list.offerLast(40);  // Add at tail

        // Peeking (check head/tail without removing)
        list.peek();         // Head
        list.peekFirst();
        list.peekLast();

        // Polling (remove + return)
        list.poll();         // Remove head
        list.pollFirst();
        list.pollLast();

        System.out.println("After Queue ops: " + list);



        // ============================================
        // 3. STACK OPERATIONS (DFS, Parentheses) — O(1)
        // ============================================
        list.push(99);       // Push at head
        list.push(100);      
        list.pop();          // Pop from head

        System.out.println("After Stack ops: " + list);



        // ============================================
        // 4. DEQUE OPERATIONS (Sliding Window) — O(1)
        // ============================================
        list.addFirst(7);
        list.addLast(8);
        list.removeFirst();
        list.removeLast();



        // ============================================
        // 5. SLOW OPERATIONS (O(n)) — Avoid in LeetCode
        // ============================================
        list.get(1);          // O(n)
        list.contains(20);    // O(n)
        list.indexOf(10);     // O(n)



        // ============================================
        // 6. MODIFY ELEMENT (O(n))
        // ============================================
        list.set(0, 111);



        // ============================================
        // 7. TO ARRAY (Sometimes useful)
        // ============================================
        Object[] arr = list.toArray();
        for (Object x : arr) {
            System.out.print(x + " ");
        }
    }
}
