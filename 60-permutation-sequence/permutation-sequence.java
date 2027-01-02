import java.util.*;

class Solution {
    public String getPermutation(int n, int k) {

        List<Integer> numbers = new ArrayList<>();

        int[] fact = new int[n];

        fact[0] = 1;

        // Calculate factorials
        for (int i = 1; i < n; i++) {
            fact[i] = fact[i - 1] * i;
        }

        // Store numbers from 1 to n
        for (int i = 1; i <= n; i++) {
            numbers.add(i);
        }

        // Convert to zero-based indexing
        k--;

        StringBuilder result = new StringBuilder();

        // Find each digit
        for (int i = n - 1; i >= 0; i--) {

            int index = k / fact[i];

            result.append(numbers.get(index));

            numbers.remove(index);

            k = k % fact[i];
        }

        return result.toString();
    }
}