class Solution {
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int islands=  0;
        boolean[][] visited = new boolean[n][m];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(!visited[i][j] && grid[i][j] == '1'){
                    islands++;
                    dfs(i, j, visited, grid);
                }
            }
        }
        return islands;
    }

    public void dfs(int r, int c, boolean[][] visited, char[][] grid){
        int rows = grid.length;
        int cols = grid[0].length;

        visited[r][c] = true;
        if(r + 1 < rows && !visited[r + 1][c] && grid[r + 1][c] == '1'){
            dfs(r+1, c, visited, grid);
        }
        if(r  - 1 >= 0 && !visited[r - 1][c] && grid[r - 1][c] == '1'){
            dfs(r - 1, c, visited, grid);
        }
        if(c + 1 < cols && !visited[r][c + 1] && grid[r][c + 1] == '1'){
            dfs(r, c + 1, visited, grid);
        }
        if(c - 1 >= 0 && !visited[r][c - 1] && grid[r][c - 1] == '1'){
            dfs(r, c - 1, visited, grid);
        }
    }
}