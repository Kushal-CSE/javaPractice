package Basics;

import java.util.Stack;

/*
--------------------------------------
STACK – LEETCODE REVISION
--------------------------------------
✔ Stack follows LIFO (Last In First Out)
✔ Common operations:
    - push()    → add element to top          → O(1)
    - pop()     → remove top element          → O(1)
    - peek()    → get top element without removing → O(1)
    - isEmpty() → check if stack is empty    → O(1)
    - search()  → 1-based position from top   → O(n)
    - empty()   → clear the stack (returns boolean)
✔ Use ArrayDeque for stack in competitive coding (faster, no legacy overhead)
*/

public class Stack_7 {
    public static void main(String[] args) {

        // --------------------- 1) Create stack ---------------------
        Stack<Integer> stack = new Stack<>();

        // --------------------- 2) Push elements --------------------
        stack.push(1);   // O(1)
        stack.push(2);   // O(1)
        stack.push(3);   // O(1)
        System.out.println("Stack: " + stack);

        // --------------------- 3) Pop element ----------------------
        stack.pop();     // O(1), removes top element
        System.out.println("After pop: " + stack);

        // --------------------- 4) Peek top element -----------------
        int top = stack.peek();  // O(1)
        System.out.println("Top element: " + top);

        // --------------------- 5) Check empty & size ----------------
        boolean isEmpty = stack.isEmpty(); // O(1)
        System.out.println("Is stack empty? " + isEmpty);

        int size = stack.size();           // O(1)
        System.out.println("Stack size: " + size);

        // --------------------- 6) Clear stack ----------------------
        stack.empty();                      // clears stack, returns boolean
        isEmpty = stack.isEmpty();
        System.out.println("Is stack empty after empty()? " + isEmpty);

        // --------------------- 7) Push again & inspect -------------
        System.out.println("Push 4: " + stack.push(4)); // returns element pushed
        System.out.println("Push 5: " + stack.push(5));
        System.out.println("Current top: " + stack.peek());
        System.out.println("Position of 4 from top: " + stack.search(4)); // 1-based
    }
}
