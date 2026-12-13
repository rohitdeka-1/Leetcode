class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Stack<Integer> st = new Stack<>();
        int[] res = new int[numCourses];
        boolean[] vis = new boolean[numCourses];
        boolean[] rec = new boolean[numCourses];

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] num : prerequisites) {
            int u = num[1];
            int v = num[0];
            adj.get(u).add(v);
        }

        for (int i = 0; i < numCourses; i++) {
            if (!vis[i]) {
                if (dfs(i, adj, st, vis, rec)) {
                    return new int[0];
                }
            }
        }

        for (int i = 0; i < res.length; i++) {
            res[i] = st.pop();
        }

        return res;
    }

    public boolean dfs(int curr, ArrayList<ArrayList<Integer>> adj, Stack<Integer> st, boolean[] vis, boolean[] rec) {
        vis[curr] = true;
        rec[curr] = true;
        for (int neigh : adj.get(curr)) {
            if (!vis[neigh]) {
                if (dfs(neigh, adj, st, vis, rec)) {
                    return true;
                } 
            }else if (rec[neigh]) {
                    return true;
                }
        }
        rec[curr] = false;
        st.push(curr);
        return false;
    }

}