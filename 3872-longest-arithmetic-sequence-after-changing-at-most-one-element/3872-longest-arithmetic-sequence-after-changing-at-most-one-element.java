
class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Longest arithmetic subarray ending at i
        for (int i = 1; i < n; i++) {

            if (i >= 2 &&
                nums[i] - nums[i - 1] ==
                nums[i - 1] - nums[i - 2]) {

                left[i] = left[i - 1] + 1;

            } else {
                left[i] = 2;
            }
        }

        // Longest arithmetic subarray starting at i
        for (int i = n - 2; i >= 0; i--) {

            if (i + 2 < n &&
                nums[i + 1] - nums[i] ==
                nums[i + 2] - nums[i + 1]) {

                right[i] = right[i + 1] + 1;

            } else {
                right[i] = 2;
            }
        }

        int ans = 3;

        // Existing arithmetic subarrays
        for (int x : left) {
            ans = Math.max(ans, x);
        }

        // Replace first or last element
        ans = Math.max(ans, left[n - 2] + 1);
        ans = Math.max(ans, right[1] + 1);

        // Replace an element in the middle
        for (int i = 1; i < n - 1; i++) {

            ans = Math.max(ans, left[i - 1] + 1);
            ans = Math.max(ans, right[i + 1] + 1);

            int diff = nums[i + 1] - nums[i - 1];

            // Check whether middle value can be an integer
            if (diff % 2 == 0) {

                int d = diff / 2;

                int l = 1;
                int r = 1;

                if (i > 1 &&
                    nums[i - 1] - nums[i - 2] == d) {
                    l = left[i - 1];
                }

                if (i + 2 < n &&
                    nums[i + 2] - nums[i + 1] == d) {
                    r = right[i + 1];
                }

                ans = Math.max(ans, l + 1 + r);
            }
        }

        return Math.min(n, ans);
    }
}
