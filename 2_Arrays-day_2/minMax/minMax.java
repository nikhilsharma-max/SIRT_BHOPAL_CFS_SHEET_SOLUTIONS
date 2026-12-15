
public class minMax {
    public static void main(String[] args) {
        int arr[] = {1,4,2,-4,5,64,2};
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for(int num:arr){
            min = Math.min(min,num);
            max = Math.max(max,num);
        }
        System.out.println("MIN: "+min+" MAX: "+max);
    }
}
