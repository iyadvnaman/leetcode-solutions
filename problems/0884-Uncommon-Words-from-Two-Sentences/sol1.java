// ==========================================================
// 884. Uncommon Words from Two Sentences
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 2 ms (Beats 100%)
// Memory     : 43 MB (Beats 36%)
// Link       : https://leetcode.com/problems/uncommon-words-from-two-sentences/
// ==========================================================

class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        HashMap<String , Integer > mp = new HashMap<>();

        String [] arr1 = s1.split(" ");
        String [] arr2 = s2.split(" ");


        for(String s:arr1){
            mp.put(s , mp.getOrDefault(s,0)+1);
        }

        for(String s:arr2){
            mp.put(s, mp.getOrDefault(s,0)+1);
        }

        ArrayList<String> ans = new ArrayList<>();

        for(String key:mp.keySet()){
            if(mp.get(key)==1){
                ans.add(key);
            }
        }
        return ans.toArray(new String[0]);
    }
}