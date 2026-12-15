public class sumElements {
    public static void main(String[] args) {
        int arr[] = {1,4,2,-4,5,64,2};
        int sum = 0;
        for(int i = 0;i<arr.length;i++){
            sum+=arr[i];
        }
        System.out.println("Sum of Array Elements: "+sum);
    }
}
