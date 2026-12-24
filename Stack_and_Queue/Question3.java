import java.util.*;
public class Question3 {
    public static void main(String[] args) {
        String s = "abcd";
        Stack<Character> st = new Stack<>();
        for(int i = 0;i<s.length();i++){
            char ch = s.charAt(i);
            st.push(ch);
        }
        //System.out.println(st.size());
        while(!st.isEmpty()){
            char ch = st.pop();
            System.out.print(ch);
        }
    }
}
