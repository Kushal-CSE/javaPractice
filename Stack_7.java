package src.Basics;
import java.util.Stack;

public class Stack_7 {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        System.out.println("Stack: " + stack);
        stack.pop();
        System.out.println("After pop: " + stack);
        int top = stack.peek();
        System.out.println("Top element: " + top);
        boolean isEmpty = stack.isEmpty();
        System.out.println("Is stack empty? " + isEmpty);
        
        int size = stack.size();
        System.out.println("Stack size: " + size);
        stack.empty();
        isEmpty = stack.isEmpty();
        System.out.println("Is stack empty? " + isEmpty);

        System.out.println(stack.push(4));
        System.out.println(stack.push(5));
        System.out.println(stack.peek());
        System.out.println(stack.search(4));
    }
}
