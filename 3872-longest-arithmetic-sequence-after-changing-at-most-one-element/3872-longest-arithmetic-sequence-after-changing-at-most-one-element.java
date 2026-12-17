
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        right[n - 1] = 1;

        // Longest arithmetic subarray ending at i
        for (int i = 1; i < n; i++) {
            left[i] = 2;

            if (i >= 2 &&
                nums[i] - nums[i - 1] ==
                nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Longest arithmetic subarray starting at i
        for (int i = n - 2; i >= 0; i--) {
            right[i] = 2;

            if (i + 2 < n &&
                nums[i + 1] - nums[i] ==
                nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = 2;

        for (int x : left) {
            ans = Math.max(ans, x);
        }

        for (int i = 0; i < n; i++) {

            // Change nums[i]
            int best = 1;

            // Extend from left
            if (i > 0) {
                best = Math.max(best, left[i - 1] + 1);
            }

            // Extend from right
            if (i + 1 < n) {
                best = Math.max(best, right[i + 1] + 1);
            }

            // Connect both sides using one common difference
            if (i > 0 && i + 1 < n) {
                int diff = nums[i + 1] - nums[i - 1];

                if (diff % 2 == 0) {
                    int d = diff / 2;

                    int l = 1;
                    int r = 1;

                    if (i >= 2 &&
                        nums[i - 1] - nums[i - 2] == d) {
                        l = left[i - 1];
                    }

                    if (i + 2 < n &&
                        nums[i + 2] - nums[i + 1] == d) {
                        r = right[i + 1];
                    }

                    best = Math.max(best, l + r + 1);
                }
            }

            ans = Math.max(ans, best);
        }

        return Math.min(n, ans);
    }
}
