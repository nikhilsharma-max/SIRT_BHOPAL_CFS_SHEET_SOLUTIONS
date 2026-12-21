import java.util.*;
public class Question2{
    public static void main(String[] args) {
        HashSet<Integer> hs = new HashSet<>();
        int arr[] = {1,2,4,2,2,1};
        for(int val:arr){// for each loop
            hs.add(val);
        }

        System.out.println("Count of distinct elements in array: "+hs.size());
    }
}