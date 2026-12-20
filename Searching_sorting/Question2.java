public class Question2 {
    public static void main(String[] args) {
        int arr[] = {5,2,3,2,7};
        int n = arr.length;
        int target = 2;
        for(int i = 0;i<n;i++){
            if(arr[i]==target){
                System.out.println(i);
                break;
            }
        }    
    }
}
