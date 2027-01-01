// ==========================================================
// 78. Subsets
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 1 ms (Beats 99%)
// Memory     : 44.1 MB (Beats 8%)
// Link       : https://leetcode.com/problems/subsets/
// ==========================================================

class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(0, nums, new ArrayList<>(), ans);
        return ans;
    }

    void solve(int i, int[] nums, List<Integer> temp,List<List<Integer>> ans) {
        if (i == nums.length) {
            ans.add(new ArrayList<>(temp));
            return;
        }
        // Include -> TAKE
        temp.add(nums[i]);
        solve(i + 1, nums, temp, ans);
        // Exclude -> NOT TAKE
        temp.remove(temp.size() - 1);
        solve(i + 1, nums, temp, ans);
    }
}