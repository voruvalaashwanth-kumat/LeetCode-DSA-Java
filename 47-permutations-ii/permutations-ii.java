import java.util.*;

class Solution {

    public List<List<Integer>> permuteUnique(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        List<Integer> current = new ArrayList<>();

        boolean[] used = new boolean[nums.length];

        Arrays.sort(nums);

        backtrack(nums, current, used, result);

        return result;
    }

    public void backtrack(int[] nums,
                          List<Integer> current,
                          boolean[] used,
                          List<List<Integer>> result) {

        // Base condition
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            // Already used element
            if (used[i]) {
                continue;
            }

            // Skip duplicate elements
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) {
                continue;
            }

            // Select element
            current.add(nums[i]);
            used[i] = true;

            // Recursive call
            backtrack(nums, current, used, result);

            // Backtracking
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }
}