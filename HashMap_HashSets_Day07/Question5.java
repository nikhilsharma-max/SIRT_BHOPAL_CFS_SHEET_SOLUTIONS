
import java.util.HashMap;

public class Question5 {
    public static void main(String[] args) {
        int arr[] = {2,3,5,2,5,7};
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int val:arr){
            hm.put(val,hm.getOrDefault(val, 0)+1);
        }
        System.out.println(hm);
    }
}
