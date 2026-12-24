import java.util.*;
public class Question4 {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(5);
        st.push(7);
        st.push(8);
        st.push(11);
        //st.push(1);
        int count = 0;
        while(!st.isEmpty()){
            count++;
            st.pop();
        }
System.out.println("size of stack: "+count);
    }
}
