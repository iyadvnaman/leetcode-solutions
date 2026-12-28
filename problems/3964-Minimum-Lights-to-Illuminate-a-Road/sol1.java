// ==========================================================
// 3964. Minimum Lights to Illuminate a Road
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 9 ms (Beats 84%)
// Memory     : 193.6 MB (Beats 24%)
// Link       : https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/
// ==========================================================

class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n];
        Arrays.fill(diff, 0);

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int L = Math.max(0, i - lights[i]);
                int R = Math.min(n - 1, i + lights[i]);

                diff[L] += 1;
                if (R + 1 < n) {
                    diff[R + 1] -= 1;
                }
            }
        }
        int cumSum = 0;
        int result = 0;

        for (int i = 0; i < n; i++) {
            cumSum += diff[i];

            if (cumSum == 0) {
                result += 1;

                cumSum += 1;

                int R = Math.min(n - 1, i + 2);

                if (R + 1 < n) {
                    diff[R + 1] -= 1;
                }
            }
        }
        return result;
    }
}