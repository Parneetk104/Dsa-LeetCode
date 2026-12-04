class Solution {
    public int findCircleNum(int[][] isConnected) {
       
        int count = 0;
        int V = isConnected.length;
         boolean[] visited = new boolean[V];
        for(int i = 0; i < V; i++){
            if(!visited[i]){
                 count++;
                 connected(i, isConnected, visited);
            }
           
        }
        return count;
        
    }
    public void connected(int node, int[][] isConnected, boolean[] visited){
        int V = isConnected.length;
        visited[node] = true;
        for(int v = 0; v < V; v++){
            if(isConnected[node][v] == 1 && !visited[v]){
                connected(v, isConnected, visited);
            }
        }

    }
}