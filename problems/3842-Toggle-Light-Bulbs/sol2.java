// ==========================================================
// 3842. Toggle Light Bulbs
// Difficulty : Easy
// Language   : Java
// Solution   : #2
// Runtime    : 8 ms (Beats 39%)
// Memory     : 46.3 MB (Beats 54%)
// Link       : https://leetcode.com/problems/toggle-light-bulbs/
// ==========================================================

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet <Integer> set = new HashSet<>();

        for(int i=0;i<bulbs.size();i++){
            int num = bulbs.get(i);
            if(set.contains(num)){
                set.remove(num);
            }
            else{
                set.add(num);
            }
        }
        List<Integer> l = new ArrayList<>(set);
        Collections.sort(l);
        return l;
    }
}