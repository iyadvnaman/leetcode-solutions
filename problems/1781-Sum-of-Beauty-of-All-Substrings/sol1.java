// ==========================================================
// 1781. Sum of Beauty of All Substrings
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 76 ms (Beats 49%)
// Memory     : 43.8 MB (Beats 57%)
// Link       : https://leetcode.com/problems/sum-of-beauty-of-all-substrings/
// ==========================================================

class Solution {
    public int beautySum(String s) {
        int n = s.length();
        int ans = 0;

        for(int i = 0; i < n; i++){
           int[] frq = new int[26];
           for(int j = i; j < n; j++){
                frq[s.charAt(j) - 'a']++;
                int maxFrq = 0;
                int minFrq = Integer.MAX_VALUE;

                for(int f : frq){
                    if(f > 0){
                        maxFrq = Math.max(maxFrq, f);
                        minFrq = Math.min(minFrq, f);
                    }
                }
                ans += (maxFrq - minFrq);
           }
        }
        return ans;
    }
}