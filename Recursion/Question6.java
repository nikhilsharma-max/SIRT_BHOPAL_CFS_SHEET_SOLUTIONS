public class Question6 {
    public static void main(String[] args) {
        int ans = getPower(5, 4);
        System.out.println(ans);
    }

    //function bna lenge
    public static int getPower(int a,int n){
        if(n<=0)return 1;
        int ans = a*getPower(a, n-1);
        return ans;
    }
}
