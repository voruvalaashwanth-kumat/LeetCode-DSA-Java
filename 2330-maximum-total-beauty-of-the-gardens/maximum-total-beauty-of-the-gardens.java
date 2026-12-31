import java.util.*;

class Solution {

    public long maximumBeauty(int[] flowers, long newFlowers,
                              int target, int full, int partial) {

        int n = flowers.length;

        Arrays.sort(flowers);

        // Count gardens that are already complete
        int complete = 0;

        while (complete < n && flowers[n - 1 - complete] >= target) {
            complete++;
        }

        // If all gardens are already complete
        if (complete == n) {
            return (long) n * full;
        }

        // Cap values at target
        for (int i = 0; i < n; i++) {
            flowers[i] = Math.min(flowers[i], target);
        }

        // Prefix sum
        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + flowers[i];
        }

        long answer = 0;
        long cost = 0;

        // i = number of incomplete gardens
        for (int i = n - complete; i >= 0; i--) {

            if (cost > newFlowers) {
                break;
            }

            long remaining = newFlowers - cost;
            long beauty;

            if (i == 0) {
                beauty = (long) n * full;
            } else {

                int low = flowers[0];
                int high = target - 1;
                int bestMin = low;

                while (low <= high) {

                    int mid = low + (high - low) / 2;

                    int count = upperBound(flowers, i, mid);

                    long required =
                        (long) mid * count - prefix[count];

                    if (required <= remaining) {
                        bestMin = mid;
                        low = mid + 1;
                    } else {
                        high = mid - 1;
                    }
                }

                beauty = (long) (n - i) * full
                       + (long) bestMin * partial;
            }

            answer = Math.max(answer, beauty);

            if (i > 0) {
                cost += target - flowers[i - 1];
            }
        }

        return answer;
    }

    private int upperBound(int[] arr, int length, int value) {

        int low = 0;
        int high = length;

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] <= value) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }
}