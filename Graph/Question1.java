import java.util.*;
public class Question1 {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0;i<3;i++){
            adj.add(new ArrayList<>());
        }

        adj.get(0).add(10);
        adj.get(0).add(20);
        adj.get(1).add(30);
        adj.get(1).add(40);
        adj.get(1).add(45);
        adj.get(2).add(50);
        adj.get(2).add(60);

        //print
        for(int i = 0;i<adj.size();i++){
            ArrayList<Integer> neigh = adj.get(i);
            for(int j = 0;j<neigh.size();j++){
                System.out.print(neigh.get(j)+" ");
            }
            System.out.println();
        }
    }
}
