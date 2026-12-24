import java.util.*;

public class Question6 {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(5);
        q.add(3);
        q.add(9);
        q.add(7);
        q.add(2);
        //[5,3,9,7,2]
        Stack<Integer> st = new Stack<>();
        //st.search(q)
        while(!q.isEmpty()){
            int val = q.remove();
            st.push(val);
        }
        while(!st.isEmpty()){
            int val = st.pop();
            q.add(val);
        }
        //printing values of reversed queue
        while(!q.isEmpty()){
            int val = q.remove();
            System.out.println(val);
        }
    }
}
