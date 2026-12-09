class Solution {
    public void count(int node, boolean[] visited, int[][] isConnected){
        int V = isConnected.length;
       
        visited[node] = true;
        for(int j = 0; j < V; j++){
            if(!visited[j] && isConnected[node][j] == 1){
                count(j, visited, isConnected);
            }
        }

    }
    public int findCircleNum(int[][] isConnected) {
        int V = isConnected.length;
        boolean[] visited = new boolean[V];
        int cnt = 0;
        for(int i = 0; i < V; i++){
            if(!visited[i]){
                cnt++;
                count(i, visited, isConnected);
            }
        }
        return cnt;


        
    }
}