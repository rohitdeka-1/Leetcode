class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        Queue<Integer> queue = new LinkedList<>();

        int ver = adj.size();
        
        boolean[] vis = new boolean[ver];
        for(int[] edge: edges){
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        queue.offer(source);
        vis[source] = true;

        while(!queue.isEmpty()){
            int node = queue.poll();
            for(int neighbour: adj.get(node)){
                if(!vis[neighbour]){
                    vis[neighbour] = true;
                    queue.offer(neighbour);
                }
            }

        }

        return vis[destination];

    }
}