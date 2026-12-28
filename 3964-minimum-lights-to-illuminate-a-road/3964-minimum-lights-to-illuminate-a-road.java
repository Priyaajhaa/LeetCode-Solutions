
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark coverage of existing bulbs using difference array
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        int active = 0;
        int ans = 0;
        int coveredUntil = -1;

        for (int i = 0; i < n; i++) {
            active += diff[i];

            // Already covered by an existing or additional bulb
            if (active > 0 || i <= coveredUntil) {
                continue;
            }

            // Install additional bulb at i + 1 if possible
            int pos = Math.min(i + 1, n - 1);

            ans++;
            coveredUntil = pos + 1;
        }

        return ans;
    }
}
