import java.util.*;
public class Question1 {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(3);
        //{10,20}
        int val = st.pop();
        System.out.println(val);
        System.out.println(st.isEmpty());
        int val2 = st.peek();
        System.out.println(val2);//?
    }
}
