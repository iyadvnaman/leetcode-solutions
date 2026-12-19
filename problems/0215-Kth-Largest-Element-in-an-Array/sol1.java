// ==========================================================
// 215. Kth Largest Element in an Array
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 71 ms (Beats 45%)
// Memory     : 73.4 MB (Beats 81%)
// Link       : https://leetcode.com/problems/kth-largest-element-in-an-array/
// ==========================================================

class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue < Integer > heap = new PriorityQueue<>();
        for (int num:nums){
            heap.offer(num);
            if(heap.size()>k){
                heap.poll();
            }
        }
        return heap.peek();
    }
}