class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int start = Math.max(0, i - v);
                int end = Math.min(n - 1, i + v);

                diff[start]++;
                diff[end + 1]--;
            }
        }

        int ans = 0;
        int sum = 0;
        int next = 0;

        for (int i = 0; i < n; i++) {
            sum += diff[i];

            if (sum == 0 && i >= next) {
                ans++;
                next = i + 3;
            }
        }

        return ans;
    }
}