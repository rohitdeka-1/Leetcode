class Solution {

    public static void bfs(int source,boolean[] vis, List<List<Integer>> rooms){

        Queue<Integer> q = new LinkedList<>();

        q.add(source);
        while(!q.isEmpty()){
            int front = q.poll();
            for(int neighbour : rooms.get(front)){
                if(!vis[neighbour] ){
                    vis[neighbour] = true;
                    q.offer(neighbour);
                }
            }
        }

    }
    
    
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean vis[] = new boolean[rooms.size()];
        vis[0] = true;
        bfs(0, vis,rooms);

        for(boolean elem :  vis){
            if(elem == false){
                return false;
            }
        }

        return true;

    }
}