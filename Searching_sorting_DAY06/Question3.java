import java.util.Arrays;

public class Question3 {
    public static void main(String[] args) {
        // Bubble sort algorithm -- Ascending sort
        int arr[] = {9,10,6,11,2,15};
        int n = arr.length;
        for(int turn = 0;turn<n-1;turn++){
            for(int j = 0;j<n-turn-1;j++){
                if(arr[j]>arr[j+1]){
                    //swap
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
