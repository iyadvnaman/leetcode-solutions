// ==========================================================
// 210. Course Schedule II
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 6 ms (Beats 52%)
// Memory     : 46.3 MB (Beats 69%)
// Link       : https://leetcode.com/problems/course-schedule-ii/
// ==========================================================

class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        int[] indegree = new int[numCourses];

        for (int i = 0; i < prerequisites.length; i++) {

            int a = prerequisites[i][0];
            int b = prerequisites[i][1];

            adj.get(b).add(a);
            indegree[a]++;
        }

        Queue<Integer> q = new LinkedList<>();
        int [] ans = new int[numCourses];
        int a = 0;
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }
        while(q.size()>0){
            int front = q.remove();
            ans[a++] = front;
            for(int ele:adj.get(front)){
                indegree[ele]--;
                if(indegree[ele]==0){
                    q.add(ele);
                }
            }
        }
        if(a!=numCourses) return new int[0];
        return ans;
    }
}