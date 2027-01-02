import java.util.*;

class Solution {

    public List<List<Integer>> combine(int n, int k) {

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        backtrack(1, n, k, current, result);

        return result;
    }

    public void backtrack(int start, int n, int k,
                          List<Integer> current,
                          List<List<Integer>> result) {

        // If current combination contains k numbers
        if (current.size() == k) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Choose numbers from start to n
        for (int i = start; i <= n; i++) {

            // Choose the number
            current.add(i);

            // Explore the next numbers
            backtrack(i + 1, n, k, current, result);

            // Remove the last number (backtracking)
            current.remove(current.size() - 1);
        }
    }
}