class Solution {
    public int numIslands(char[][] grid) {
        int island = 0;
        int rows  = grid.length;
        int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                if(grid[i][j] == '1' && !visited[i][j]){
                    island++;
                    dfs(i, j, grid, visited);
                }
            }
        }
        return island;
        
    }

    public void dfs(int r, int c, char[][] grid, boolean[][] visited){
        int rows  = grid.length;
        int cols = grid[0].length;
        visited[r][c] = true;
        if(r + 1 < rows && grid[r+1][c]  == '1' && !visited[r+1][c]){
            dfs(r + 1, c, grid, visited);
        }
        if(r - 1 >= 0 && grid[r-1][c]  == '1' && !visited[r-1][c]){
            dfs(r - 1, c, grid, visited);
        }
        if(c + 1 < cols && grid[r][c + 1]  == '1' && !visited[r][c + 1]){
            dfs(r, c + 1, grid, visited);
        }
        if(c - 1 >= 0 && grid[r][c - 1]  == '1' && !visited[r][c - 1]){
            dfs(r, c - 1, grid, visited);
        }

    }
}