class Solution {
    public int orangesRotting(int[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        int fresh = 0;
        Queue<int[]> q = new LinkedList<>();
         // 1. Add rotten oranges to queue and count fresh oranges
        for(int i = 0; i < row; i++){
            for(int j = 0; j < col; j++){
                if(grid[i][j] == 1){
                    fresh++;
                }
                if(grid[i][j] == 2){
                    q.add(new int[]{i, j});
                }
            }
        }
        if(fresh == 0) return 0;
        int time = 0;
        while(!q.isEmpty()){
           int sz = q.size();
           boolean rottenthisMin = false;

           for(int i = 0; i < sz; i++){
               int[] curr = q.remove();
               int r = curr[0];
               int c = curr[1];

               if(r + 1 < row && grid[r + 1][c] == 1){
                  grid[r+1][c] = 2;
                  fresh--;
                  q.add(new int[]{r + 1, c});
                  rottenthisMin = true;
               }
                if(r - 1 >= 0 && grid[r - 1][c] == 1){
                  grid[r - 1][c] = 2;
                  fresh--;
                  q.add(new int[]{r - 1, c});
                  rottenthisMin = true;
               }
                if(c + 1 < col && grid[r][c + 1] == 1){
                  grid[r][c + 1] = 2;
                  fresh--;
                  q.add(new int[]{r, c + 1});
                  rottenthisMin = true;
               }
                if(c - 1 >= 0 && grid[r][c - 1] == 1){
                  grid[r][c - 1] = 2;
                  fresh--;
                  q.add(new int[]{r, c - 1});
                  rottenthisMin = true;
               }
           }
           if(rottenthisMin){
             time++;
           }
        }
        if(fresh > 0) return -1;
        return time;
    }
}