class Solution {
    public int lengthOfLIS(int[] nums) {
        int[][] dp = new int[nums.length][nums.length + 1];
        for(int[] row: dp){
            Arrays.fill(row, -1);
        }
        return recurse(0, -1, nums, dp);
    }
    public int recurse(int i, int previ, int[] nums, int[][] dp){
        if(i == nums.length) return 0;
        if(dp[i][previ + 1] != -1){
            return dp[i][previ + 1];
        }
        int notake = recurse(i + 1, previ, nums, dp);
        int take = 0;
        if(previ == -1 || nums[i] > nums[previ]){
            take = 1 + recurse(i + 1, i, nums, dp);
        }
        return dp[i][previ + 1] = Math.max(notake, take);

    }
}