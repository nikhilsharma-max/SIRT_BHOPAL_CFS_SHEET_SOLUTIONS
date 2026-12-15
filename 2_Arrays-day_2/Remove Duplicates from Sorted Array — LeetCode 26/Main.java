public class Main {
    public static void main(String[] args) {

        int[] nums = {1, 1, 2, 2, 3};

        if (nums.length == 0) {
            System.out.println(0);
            return;
        }

        int k = 1;

        for (int i = 1; i < nums.length; i++) {

            if (nums[i] != nums[k - 1]) {
                nums[k] = nums[i];
                k++;
            }
        }

        System.out.println("Unique count: " + k);

        for (int i = 0; i < k; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}

// Time Complexity: O(n)
// Each element is examined once.
// Space Complexity: O(1)