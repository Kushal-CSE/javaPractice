package src.Basics;
import java.util.Random;

import src.TCS.Horse;
import src.TCS_Qs.Haunt;
public class Import_1 {
    public static void main(String[] args) {
        Horse h = new Horse();
        h.greet();

        Haunt ha = new Haunt();
        ha.spooky();

        Random rand = new Random();
        System.out.println(rand.nextInt());
    }
}
