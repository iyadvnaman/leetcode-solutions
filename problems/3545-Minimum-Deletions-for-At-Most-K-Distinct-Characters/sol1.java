// ==========================================================
// 3545. Minimum Deletions for At Most K Distinct Characters
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 5 ms (Beats 42%)
// Memory     : 43.8 MB (Beats 22%)
// Link       : https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/
// ==========================================================

class Solution {
    public int minDeletion(String s, int k) {

        HashMap<Character, Integer> mp = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            mp.put(s.charAt(i), mp.getOrDefault(s.charAt(i), 0) + 1);
        }
        ArrayList<Integer> arr = new ArrayList<>(mp.values());
        Collections.sort(arr);

        int extra = mp.size() - k;

        int ans = 0;
        for (int i = 0; i < extra; i++) {
            ans += arr.get(i);
        }
        return ans;
    }
}