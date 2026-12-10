class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        boolean[] vis = new boolean[adj.size()];
        Queue<Integer> q = new LinkedList<>();

        for(int[] edge: edges){
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        q.offer(source);
        vis[source] = true;

        while(!q.isEmpty()){
            int front = q.poll();
            for(int neighbour: adj.get(front)){
                if(!vis[neighbour]){
                    vis[neighbour] = true;
                    q.add(neighbour);
                }
            }
        }

        return vis[destination];

    }
}