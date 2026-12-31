// Problem 210
class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Map<Integer, ArrayList<Integer>>adj = new HashMap<>();
        Queue<Integer> q = new LinkedList<>();
        int[] inorder = new int[numCourses+1];
        Arrays.fill(inorder, 0);
        List<Integer> answer = new ArrayList<>();
        for(int i=0; i<prerequisites.length; i++) {
            int u = prerequisites[i][0];
            int v = prerequisites[i][1];
            adj.putIfAbsent(v, new ArrayList<>());
            adj.get(v).add(u);
            inorder[u]++;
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
            answer.add(front);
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
        if (numCourses != 0) {
            return new int[0];
        }
        return answer.stream().mapToInt(Integer::intValue).toArray();
    }
}
