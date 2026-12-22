public class Question3 {
    public static void main(String[] args) {
        printVal(5);
    }

    public static void printVal(int n){
        //base case
        if(n==0)return;
        printVal(n-1);//back tracking--pehle n-1 ke liye call
        System.out.println(n);//work
        
    }
}
