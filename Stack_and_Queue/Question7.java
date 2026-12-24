
import java.util.Stack;

public class Question7 {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        int target = 9;
        st.push(2);
        st.push(3);
        st.push(0);
        st.push(-5);
        st.push(7);
        while(!st.isEmpty()){
            int val = st.pop();
            if(target==val){
                System.out.println("Target is present");
                break;
            }
        }
    }
}
