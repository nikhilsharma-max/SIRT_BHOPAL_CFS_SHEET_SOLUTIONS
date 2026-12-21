
import java.util.*;
public class Question1{
    public static void main(String[] args) {
        HashSet<Integer> hs = new HashSet<>();
        hs.add(2);
        hs.add(5);
        hs.add(7);
        System.out.println(hs.size());
        hs.add(2);
        System.out.println(hs.size());
        System.out.println(hs.contains(20));
    }
}