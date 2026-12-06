class Solution {
    public int[] findDegrees(int[][] matrix) {
        int r = matrix.length;
        int c = matrix[0].length;
        ArrayList<Integer> arr = new ArrayList<>();
        
        for(int i = 0; i < r; i++){
            int sum = 0;
            for(int j = 0; j < c; j++){
                sum += matrix[i][j];
            }
             arr.add(sum);
        }
        int[] ans = new int[r];
        int k = 0; 
        for(int x: arr){
            ans[k] = x;
            k++;
        }
        return ans;
    }
}