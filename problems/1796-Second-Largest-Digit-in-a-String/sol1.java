// ==========================================================
// 1796. Second Largest Digit in a String
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 2 ms (Beats 83%)
// Memory     : 43.3 MB (Beats 16%)
// Link       : https://leetcode.com/problems/second-largest-digit-in-a-string/
// ==========================================================

class Solution {
    public int secondHighest(String s) {
        int first = -1, second = -1;
        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                int d = ch - '0';
                if (d > first) {
                    second = first;
                    first = d;
                } else if (d < first && d > second)
                    second = d;
            }
        }
        return second;
    }
}