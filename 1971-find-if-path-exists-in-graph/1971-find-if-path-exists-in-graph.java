class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList());
        }

        for (int[] num : edges) {
            int u = num[0];
            int v = num[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] vis = new boolean[adj.size()];
        vis[source] = true;
        q.offer(source);

        while (!q.isEmpty()) {
            int front = q.poll();
            if (front == destination) {
                return true;
            }
            for (int neigh : adj.get(front)) {
                if (!vis[neigh]) {
                    vis[neigh] = true;
                    q.offer(neigh);
                }
            }
        }

        return false;

    }
}