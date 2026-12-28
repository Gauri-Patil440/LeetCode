
class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Mark existing bulb coverage
        for (int i = 0; i < n; i++) {

            int v = lights[i];

            if (v > 0) {

                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Prefix sum and greedy
        int count = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {

            count += diff[i];

            if (count == 0) {

                ans++;

                // New bulb covers current and next 2 positions
                count = 1;
                diff[Math.min(i + 3, n)]--;
            }
        }

        return ans;
    }
}
