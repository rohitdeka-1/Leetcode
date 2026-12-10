class Solution {
    public int findCircleNum(int[][] isConnected) {
        boolean[] vis = new boolean[isConnected.length];
        int count = 0;
        for(int i=0;i<isConnected.length;i++){
            if(!vis[i]){
                count++;
                bfs(isConnected, vis, i);
            }
        }
        return count;
    }

    public void bfs(int[][] isConnected, boolean[] vis, int source){
        vis[source] = true;
        for(int neighbour=0;neighbour<isConnected.length;neighbour++){
            if(isConnected[source][neighbour] == 1 && !vis[neighbour]){
                bfs(isConnected, vis, neighbour);
            }
        };
        return;
    }
}