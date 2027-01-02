import java.util.*;

class Solution {

    public List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        backtrack(0, nums, current, result);

        return result;
    }

    public void backtrack(int start, int[] nums,
                          List<Integer> current,
                          List<List<Integer>> result) {

        // Add the current subset
        result.add(new ArrayList<>(current));

        // Explore remaining elements
        for (int i = start; i < nums.length; i++) {

            // Choose an element
            current.add(nums[i]);

            // Explore further elements
            backtrack(i + 1, nums, current, result);

            // Backtrack
            current.remove(current.size() - 1);
        }
    }
}