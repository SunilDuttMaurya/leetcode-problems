// Problem 207
class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer, ArrayList<Integer>>adj = new HashMap<>();
        Queue<Integer> q = new LinkedList<>();
        int[] inorder = new int[numCourses+1];
        Arrays.fill(inorder, 0);
        for(int i=0; i<prerequisites.length; i++) {
            int u = prerequisites[i][0];
            int v = prerequisites[i][1];
            adj.putIfAbsent(u, new ArrayList<>());
            adj.get(u).add(v);
            inorder[v]++;
        }

        for(int i=0;i<numCourses;i++) {
            if (inorder[i] == 0) {
                q.add(i);
            }
        }

        while(q.size() > 0) {
            int front = q.peek();
            q.poll();
            numCourses--;
            if (!adj.containsKey(front)) {
                continue;
            }
            ArrayList<Integer>list = adj.get(front);
            for(int i=0;i<list.size();i++){
                inorder[list.get(i)]--;
                if (inorder[list.get(i)] == 0) {
                    q.add(list.get(i));  
                }
            }
        }
        return numCourses == 0;
    }
}
