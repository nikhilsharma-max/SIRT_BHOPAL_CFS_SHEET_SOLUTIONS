public class Question1 {
    public static void main(String[] args) {
        int sum = getSum(8);
        System.out.println(sum);
    }
    public static int getSum(int n){
        //base case
        if(n==1)return 1;
        int sum = n+getSum(n-1);
        return sum;
    }

}
