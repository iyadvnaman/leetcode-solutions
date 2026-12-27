// ==========================================================
// 3894. Traffic Signal Color
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 1 ms (Beats 100%)
// Memory     : 42.7 MB (Beats 91%)
// Link       : https://leetcode.com/problems/traffic-signal-color/
// ==========================================================

class Solution {
    public String trafficSignal(int timer) {
        if (timer == 0) {
            return "Green";
        } else if (timer == 30) {
            return "Orange";
        } else if (30 < timer && timer <= 90) {
            return "Red";
        } else {
            return "Invalid";
        }
    }
}