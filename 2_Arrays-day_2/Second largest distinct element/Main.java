public class Main {
    public static void main(String[] args) {

        int[] arr = {12, 35, 1, 10, 34, 35};

        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int x : arr) {

            if (x > largest) {
                second = largest;
                largest = x;
            }
            else if (x < largest && x > second) {
                second = x;
            }
        }

        if (second == Integer.MIN_VALUE) {
            System.out.println("No second largest element");
        } else {
            System.out.println("Second largest: "+second);
        }
    }
}

// Time Complexity: O(n)
// One traversal of the array.
// Space Complexity: O(1)