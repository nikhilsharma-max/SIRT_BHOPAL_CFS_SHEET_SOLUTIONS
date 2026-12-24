import java.util.*;

public class Question5 {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(5);
        q.add(3);
        q.add(0);
        q.add(7);
        q.add(2);
        int maxEl = Integer.MIN_VALUE;//
        while(!q.isEmpty()){
            int val = q.remove();
            maxEl = Math.max(maxEl,val);//
        }
        System.out.println("Max element in queue: "+maxEl);

    }
}
