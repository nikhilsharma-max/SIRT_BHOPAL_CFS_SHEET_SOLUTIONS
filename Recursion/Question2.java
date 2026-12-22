public class Question2 {
    public static void main(String[] args) {
        printVal(4);
    }
    //new method banauga for recursion
    public static void printVal(int n){
        if(n==0)return;
        System.out.println(n);
        printVal(n-1);
    }
}
