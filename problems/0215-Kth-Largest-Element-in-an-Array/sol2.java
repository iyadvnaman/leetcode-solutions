// ==========================================================
// 215. Kth Largest Element in an Array
// Difficulty : Medium
// Language   : Java
// Solution   : #2
// Runtime    : 70 ms (Beats 57%)
// Memory     : 73.4 MB (Beats 83%)
// Link       : https://leetcode.com/problems/kth-largest-element-in-an-array/
// ==========================================================

class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int num:nums){
            pq.offer(num);
            if(pq.size()>k){
                pq.poll();
            }
        }
        return pq.peek();
    }
}