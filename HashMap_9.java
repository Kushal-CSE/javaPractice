package src.Basics;
import java.util.HashMap;

public class HashMap_9 {
    public static void main(String[] args) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(1, 100);
        map.put(2, 200);
        map.put(3, 300);
        System.out.println("HashMap: " + map);
        map.remove(2);
        System.out.println("After removing key 2: " + map);
        map.clear();
        map.put(1, 111);
        map.put(2, 222);
        map.containsKey(1);
        map.containsValue(111);
        map.isEmpty();
        map.keySet();
        map.put(1, 10);
        map.size();
        map.get(1);
        map.getOrDefault(1, 0);
        map.values();
        map.entrySet();
        map.replace(1, 1000);
        map.putIfAbsent(3, 3000);
        System.out.println("Final HashMap: " + map.toString());
    }
}
