package src.Basics;
import java.util.Enumeration;
import java.util.Hashtable;

public class HashTable_10 {
    public static void main(String[] args) {
        Hashtable<Integer, String> hashtable = new Hashtable<Integer, String>();
        hashtable.put(1, "Apple");
        hashtable.put(2, "Banana");
        hashtable.put(3, "Cherry");
        hashtable.contains(2);
        hashtable.containsValue("Banana");
        System.out.println("Hashtable: " + hashtable);
        hashtable.contains(3);
        hashtable.containsValue("Grapes");

        Enumeration<String> enumeration = hashtable.elements();
      
        while(enumeration.hasMoreElements()) {
            System.out.println(enumeration.nextElement());
        }

        hashtable.get(1);
        hashtable.getOrDefault(9, "Song");
        hashtable.isEmpty();
        
    }
    
}
