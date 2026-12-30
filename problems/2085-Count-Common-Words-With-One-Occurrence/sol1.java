// ==========================================================
// 2085. Count Common Words With One Occurrence
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 7 ms (Beats 81%)
// Memory     : 45.9 MB (Beats 24%)
// Link       : https://leetcode.com/problems/count-common-words-with-one-occurrence/
// ==========================================================

class Solution {
    public int countWords(String[] words1, String[] words2) {
        HashMap<String, Integer> mp1 = new HashMap<>();
        for (String s1 : words1) {
            mp1.put(s1, mp1.getOrDefault(s1, 0) + 1);
        }

        HashMap<String, Integer> mp2 = new HashMap<>();
        for (String s2 : words2) {
            mp2.put(s2, mp2.getOrDefault(s2, 0) + 1);
        }

        int cnt = 0;
        for (String ch : mp1.keySet()) {

            if (mp1.get(ch) == 1 && mp2.getOrDefault(ch, 0) == 1) {
                cnt++;
            }
        }
        return cnt;
    }
}