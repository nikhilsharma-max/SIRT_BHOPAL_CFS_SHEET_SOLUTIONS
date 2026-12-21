import java.util.HashMap;

public class Question6 {
    public static void main(String[] args) {
        int arr[] = {2,3,5,2,5,5,7};
        HashMap<Integer,Integer> hm = new HashMap<>();
        int maxFreq = 1;
        for(int val:arr){
            hm.put(val,hm.getOrDefault(val, 0)+1);
            maxFreq = Math.max(maxFreq, hm.get(val));
        }
        //maxFreq variable mai maximum freq. store ho gyi hogi
        for(int key:hm.keySet()){
            if(hm.get(key)==maxFreq){
                System.out.println(key);
            }
        }
    }
}
