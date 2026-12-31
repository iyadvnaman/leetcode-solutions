// ==========================================================
// 1791. Find Center of Star Graph
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 3 ms (Beats 24%)
// Memory     : 108.2 MB (Beats 100%)
// Link       : https://leetcode.com/problems/find-center-of-star-graph/
// ==========================================================

class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
        int[] indegree = new int[n + 2];

        for (int i = 0; i < n; i++) {
            int a = edges[i][0];
            int b = edges[i][1];

            indegree[a]++;
            indegree[b]++;
        }

        int ans = 0;
        int max = 0;

        for (int i = 0; i < indegree.length; i++) {
            if (max < indegree[i]) {
                max = indegree[i];
                ans = i;
            }
        }
        return ans;
    }
}