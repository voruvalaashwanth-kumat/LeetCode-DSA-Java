import java.util.*;

class Solution {
    public int maximumProduct(int[] nums, int k) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        // Insert all array elements into Min Heap
        for (int num : nums) {
            pq.add(num);
        }

        // Perform k operations
        for (int i = 0; i < k; i++) {

            int smallest = pq.poll();

            smallest++;

            pq.add(smallest);
        }

        // Calculate product
        long product = 1;
        int mod = 1000000007;

        while (!pq.isEmpty()) {
            product = (product * pq.poll()) % mod;
        }

        return (int) product;
    }
}