public class Main {
    public static void main(String[] args) {

        int[] nums = {3, 0, 1};

        int n = nums.length;

        int expectedSum = n * (n + 1) / 2;

        int actualSum = 0;

        for (int x : nums) {
            actualSum += x;
        }

        System.out.println(expectedSum - actualSum);
    }
}

// Time Complexity: O(n)
// Calculate the sum by traversing the array.
// Space Complexity: O(1)