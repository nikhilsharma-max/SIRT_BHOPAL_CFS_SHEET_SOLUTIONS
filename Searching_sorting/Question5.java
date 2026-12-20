import java.util.Arrays;

public class Question5 {
    public static void main(String[] args) {
        //Selection sort algorithm
        int arr[] = {64,25,12,22};
        int n = arr.length;
        for(int i = 0;i<n-1;i++){
            int minPos = i;
            for(int j = i+1;j<n;j++){
                if(arr[minPos]>arr[j]){
                    minPos = j;
                }
            }
            //minPos variable mai minimum position store ho gyi hogi
            //swap (minPos,i)
            int temp = arr[minPos];
            arr[minPos] = arr[i];
            arr[i] = temp;
        }
        System.out.println(Arrays.toString(arr));
    }
}
