import java.util.*;
public class Question5 {
    public static void main(String[] args) {
       
        char name[] = {'p','r','a','c','h','i'};
        int n = name.length;
        for(int i = 0;i<n/2;i++){
            //swap
            char temp = name[i];
            name[i] = name[n-i-1];
            name[n-i-1] = temp;
        }
        System.out.println(Arrays.toString(name));
    }
}
