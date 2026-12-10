function findCircleNum(isConnected: number[][]): number {
    const n:number = isConnected.length;
    const vis: boolean[] = Array(n).fill(false);
    let result: number = 0;
    for(let i=0;i<n;i++){
        if(!vis[i]){
            result++;
            dfs(isConnected, vis, n, result,i);
        }
    }
    return result;
};


function dfs(isConnected: number[][], vis: boolean[], n : number ,result: number, source: number):void{
    vis[source] = true;
    for(let neighbour=0;neighbour<isConnected.length;neighbour++){
        if(isConnected[source][neighbour] == 1 && vis[neighbour]==false ){
            dfs(isConnected, vis, n, result, neighbour);
        }
    }

}