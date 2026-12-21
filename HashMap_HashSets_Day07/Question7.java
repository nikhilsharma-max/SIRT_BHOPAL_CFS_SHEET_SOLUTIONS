import java.util.HashMap;

public class Question7 {
    public static void main(String[] args) {
        String s = "aabcdde";
        HashMap<Character,Integer> hm = new HashMap<>();
        for(int i = 0;i<s.length();i++){
            char ch = s.charAt(i);
            hm.put(ch,hm.getOrDefault(ch, 0)+1);
        }
        //System.out.println(hm);
        for(char ch:hm.keySet()){
            System.out.println(ch);
        }
    }
}
