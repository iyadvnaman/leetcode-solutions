// ==========================================================
// 210. Course Schedule II
// Difficulty : Medium
// Language   : Java
// Solution   : #2
// Runtime    : 7 ms (Beats 35%)
// Memory     : 46.6 MB (Beats 36%)
// Link       : https://leetcode.com/problems/course-schedule-ii/
// ==========================================================

class Solution {
    public int[] findOrder(int n, int[][] prerequisites) {

        List<List<Integer>> ll = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            ll.add(new ArrayList<>());
        }
        int[] indegree = new int[n];
        for (int i = 0; i < prerequisites.length; i++) {
            ll.get(prerequisites[i][1]).add(prerequisites[i][0]);
            indegree[prerequisites[i][0]]++;
        }

        Queue<Integer> q= new LinkedList<>();
        for(int i=0;i<n;i++){
            if(indegree[i] == 0){
                q.add(i);
            }
        }
        List<Integer> l = new ArrayList<>();
        while(!q.isEmpty()){
            int node = q.peek();
            q.remove();
            l.add(node);

            for(int nei:ll.get(node)){
                indegree[nei]--;
                if(indegree[nei]==0){
                    q.add(nei);
                }
            }
        }
        int [] arr = new int [l.size()];
        for(int i=0;i<l.size();i++){
            arr[i] = l.get(i);
        }
        if(l.size()!=n) return new int [0];
        return arr;
    }
}