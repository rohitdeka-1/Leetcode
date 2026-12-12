class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }

        for(int[] num: prerequisites ){
            int course = num[0];
            int pre = num[1];
        
            adj.get(pre).add(course);
        }

        boolean[] vis = new boolean[numCourses];
        boolean[] rec = new boolean[numCourses];

      
        for(int i=0;i<numCourses;i++){
            if(!vis[i]){
                if (dfs(i, vis, rec, adj)){
                    return false;
                }
            }
        }
        
        return true;

    }

    static boolean dfs(int i, boolean[] vis, boolean[] rec, ArrayList<ArrayList<Integer>> adj){

        vis[i] = true;
        rec[i] = true;

        for(int neighbour : adj.get(i)){
            if(!vis[neighbour]){
                if(dfs(neighbour, vis, rec, adj)){
                    return true;
                };
            } else if(rec[neighbour]) {
                return true;
            }
        }
        rec[i] = false;
        return false;

    }

}