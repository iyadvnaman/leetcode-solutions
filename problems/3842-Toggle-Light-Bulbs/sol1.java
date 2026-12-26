// ==========================================================
// 3842. Toggle Light Bulbs
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 7 ms (Beats 44%)
// Memory     : 46.3 MB (Beats 34%)
// Link       : https://leetcode.com/problems/toggle-light-bulbs/
// ==========================================================

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> set = new HashSet<>();

        for(int i=0;i<bulbs.size();i++){
            if(set.contains(bulbs.get(i))){
                set.remove(bulbs.get(i));
            }
            else{
                set.add(bulbs.get(i));
            }
        }
        List <Integer> list = new ArrayList<>(set);
        Collections.sort(list);
        return list;
    }
}