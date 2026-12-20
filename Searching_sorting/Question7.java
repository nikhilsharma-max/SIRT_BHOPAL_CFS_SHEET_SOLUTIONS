import java.util.*;
public class Question7 {
    public static void main(String[] args) {
        int arr[] = {3,2,5,1,6,8};
        Arrays.sort(arr);
        int n = arr.length;
        System.out.println("Min val: "+arr[0]);
        System.out.println("Max val: "+arr[n-1]);
    }
}
