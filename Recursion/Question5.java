public class Question5 {
    public static void main(String[] args) {
        int term = getFibTerm(5);
        System.out.println(term);
    }
    //0,1,1,2,3,5
    public static int getFibTerm(int n){
        if(n==0)return 0;
        if(n==1)return 1;
        int val = getFibTerm(n-1)+getFibTerm(n-2);
        return  val;
    }
}
