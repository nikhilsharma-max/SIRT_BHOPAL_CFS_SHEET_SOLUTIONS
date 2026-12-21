
public class Question6 {
    public static void main(String[] args) {
        int arr[] = {1,3,5,7,9,11};
        int target = 9;
        int n = arr.length;
        int l = 0;
        int r =  n-1;
        while(l<=r){
            int mid = (l+r)/2;
            if(arr[mid]==target){
                System.out.println("Target found at: "+mid);
                break;
            }
            if(arr[mid]<target){
                l = mid+1;
            }else{
                r = mid-1;
            }
        }
    }
}
