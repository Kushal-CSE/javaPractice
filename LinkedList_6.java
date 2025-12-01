package src.Basics;
import java.util.LinkedList;
import java.util.Arrays;

public class LinkedList_6 {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        list.add(1);
        list.addLast(2);
        list.addFirst(0);
        System.out.println("LinkedList: " + list);
        list.removeFirst();
        list.removeLast();
        list.remove(1);
        list.clear();
        list.addAll(Arrays.asList(10,20,30,40,50));
        list.element();
        list.get(2);
        list.getFirst();
        list.getLast();
        list.contains(20);
        list.isEmpty();
        list.indexOf(20);
        list.lastIndexOf(10);
        list.offer(8);
        list.offerFirst(7);
        list.offerLast(9);
        System.out.println(list);
        list.peek();
        list.peekFirst();
        list.peekLast();
        list.poll();
        list.pollFirst();
        list.pollLast();
        list.pop();
        list.push(5);
        list.set(1,15);
        list.size();
        Object[] array = list.toArray();
        for(Object obj : array) {
            System.out.print(obj + " ");
        }
    }
}
