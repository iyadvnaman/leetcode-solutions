// ==========================================================
// 2053. Kth Distinct String in an Array
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 7 ms (Beats 77%)
// Memory     : 45.5 MB (Beats 71%)
// Link       : https://leetcode.com/problems/kth-distinct-string-in-an-array/
// ==========================================================

class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String , Integer > mp = new HashMap<>();

        for(String s:arr){
            mp.put(s,mp.getOrDefault(s,0)+1);
        }

        for(String s : arr){
            if(mp.get(s)==1){
                k--;
                if(k==0) return s;
            }
        }
        return "";
    }
}