// ==========================================================
// 278. First Bad Version
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 14 ms (Beats 65%)
// Memory     : 41.9 MB (Beats 7%)
// Link       : https://leetcode.com/problems/first-bad-version/
// ==========================================================

/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int l = 1;
        int h = n;

        while(l<=h){
            int mid = l+(h-l)/2;

            if(isBadVersion(mid)){
                h = mid -1 ; 
            }
            else {
                l = mid + 1;
            }
        }
        return l;
    }
}