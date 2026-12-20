import java.util.*;
public class Arrayl {
    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();
        al.add(7);//{7,5}
        al.add(5);
        System.out.println(al.get(0));
        System.out.println(al.size());
        al.add(3);
        al.add(5);
        System.out.println(al.size());
        al.remove(0);
        System.out.println(al.size());

    }
}
