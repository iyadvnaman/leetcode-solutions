// ==========================================================
// 207. Course Schedule
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 8 ms (Beats 33%)
// Memory     : 46.7 MB (Beats 34%)
// Link       : https://leetcode.com/problems/course-schedule/
// ==========================================================

// BFS SOLUTION

class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {

        // Graph Form krna
        List<List<Integer>> ll = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            ll.add(new ArrayList<>());
        }
        // IN OUT Calculation
        int[] indegree = new int[numCourses];

        for (int i = 0; i < prerequisites.length; i++) {
            int a = prerequisites[i][0];
            int b = prerequisites[i][1];
            ll.get(b).add(a);
            indegree[a]++;
        }
        // jinki degree one add them into queue
        // Add courses having indegree 0
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }
        // 
        List<Integer> l = new ArrayList<>();
        while (!q.isEmpty()) {
            int node = q.peek();

            q.remove();
            l.add(node);

            for (int nei : ll.get(node)) {
                indegree[nei]--;
                if (indegree[nei] == 0) {
                    q.add(nei);
                }
            }
        }
        if (l.size() == numCourses)
            return true;
        return false;
    }
}