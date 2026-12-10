class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        //toposort using kahn's algorithm
        List<List<Integer>> adj = new ArrayList<>();
        int[] ans = new int[numCourses];
        for(int i = 0; i<numCourses; i++){
            adj.add(new ArrayList<>());
        }
        for(int i = 0; i<prerequisites.length; i++){
            adj.get(prerequisites[i][1]).add(prerequisites[i][0]);
        }
        int[] indegree = new int[numCourses];
        for(int i = 0; i<adj.size(); i++){
            List<Integer> curr = adj.get(i);
            for(int j : curr){
                indegree[j]++;
            }
        }
        int index = 0;
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i<indegree.length; i++){
            if(indegree[i] == 0) q.offer(i);
        }
        while(!q.isEmpty()){
            int curr = q.poll();
            ans[index++] = curr;

            List<Integer> list = adj.get(curr);
            for(int i : list){
                indegree[i]--;
                if(indegree[i] == 0) q.offer(i);
            }
        }
        return index == ans.length ? ans : new int[]{};

    }
}
