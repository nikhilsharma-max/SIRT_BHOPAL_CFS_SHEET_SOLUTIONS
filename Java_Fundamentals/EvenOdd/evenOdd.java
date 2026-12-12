
import java.util.*;
public class evenOdd{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Kindly enter the number to check: ");
        int n = sc.nextInt();
        if(n%2==0){
            System.out.println("Entered number is even");
        }else{
            System.out.println("Entered number is odd");
        }
    }
}