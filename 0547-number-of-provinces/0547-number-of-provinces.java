class Solution {
    public int findCircleNum(int[][] isConnected) {
        int count = 0;
        boolean[] vis = new boolean[isConnected.length];
        for(int i=0;i<isConnected.length;i++){
            if(!vis[i]){
                count++;
                bfs(i, vis, isConnected);
            }
        }
     
        return count;
    }

    public void bfs(int source, boolean[] vis, int[][] isConnected ){
        Queue<Integer> queue = new LinkedList<>();
        vis[source] = true;
        queue.offer(source);
        
        while(!queue.isEmpty()){
            int front = queue.poll();

            for(int j=0;j<isConnected.length;j++){
                if(isConnected[front][j]==1 && !(vis[j]) ){
                    vis[j] = true;
                    queue.offer(j);
                }
            }
        }
        return;
    }

}