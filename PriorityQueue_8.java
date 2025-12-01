package src.Basics;
import java.util.PriorityQueue;

public class PriorityQueue_8 {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(5);
        pq.add(1);
        pq.add(3);
        System.out.println("PriorityQueue: " + pq);
        pq.poll();
        System.out.println("After poll: " + pq);
        int head = pq.peek();
        System.out.println("Head element: " + head);
        boolean isEmpty = pq.isEmpty();
        System.out.println("Is PriorityQueue empty? " + isEmpty);
        int size = pq.size();
        System.out.println("PriorityQueue size: " + size);
        
    }
}
