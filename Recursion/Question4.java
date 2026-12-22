public class Question4 {
    public static void main(String[] args) {
        int product = getFactorial(5);
        System.out.println(product);
    }
    //new method
    public static int getFactorial(int n){
        if(n==0)return 1;
        int product = n*getFactorial(n-1);
        return product;
    }
}
