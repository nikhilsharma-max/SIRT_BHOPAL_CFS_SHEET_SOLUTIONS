import java.util.*;

public class Question4 {
    public static void main(String[] args) {
        HashMap<Character,Integer> hm = new HashMap<>();
        hm.put('a',1);
        hm.put('d',4);
        hm.put('d',6);
        hm.put('b',2);
        hm.put('c', 5);

        System.out.println(hm);

        // printing keys
        for(char key:hm.keySet()){
            System.out.println(key);
        }

        //printing values
        for(int val:hm.values()){
            System.out.println(val);
        }
    }
}
