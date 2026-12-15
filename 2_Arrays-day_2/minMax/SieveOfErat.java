import java.util.*;
// TC: O(n*log(log(n)))
public class SieveOfErat {
    public static void main(String[] args) {
        int n = 500;
        boolean prime[] = new boolean[n+1];
        Arrays.fill(prime,true);
        prime[0] = false;
        prime[1] = false;
        for(int p = 2;p*p<=n;p++){
            if(prime[p])
            for(int i = p*p;i<=n;i+=p){
                prime[i] = false;
            }
        }
        for(int i = 0;i<=n;i++){
            if(prime[i]){
                System.out.print(i+"-->");
            }
        }
    }
}
