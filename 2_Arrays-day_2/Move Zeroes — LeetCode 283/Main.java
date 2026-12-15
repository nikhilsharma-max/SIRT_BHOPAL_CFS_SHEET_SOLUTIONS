import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        int[] nums = {0, 1, 0, 3, 12};

        int index = 0;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] != 0) {
                nums[index] = nums[i];
                index++;
            }
        }

        while (index < nums.length) {
            nums[index] = 0;
            index++;
        }

        System.out.println(Arrays.toString(nums));
    }
}

// Time Complexity: O(n)
// One traversal plus filling the remaining positions.
// Space Complexity: O(1)