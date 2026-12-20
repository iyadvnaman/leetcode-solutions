// ==========================================================
// 1961. Check If String Is a Prefix of Array
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 2 ms (Beats 21%)
// Memory     : 43.2 MB (Beats 46%)
// Link       : https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/
// ==========================================================

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String nword = "";
        for(int i=0;i<words.length;i++){
            nword +=words[i];
            if(nword.equals(s))return true;
            if(nword.length() > s.length())return false;
        }
        return false;
    }
}