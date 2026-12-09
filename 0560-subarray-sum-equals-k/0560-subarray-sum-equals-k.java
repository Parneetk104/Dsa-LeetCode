class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int currSum = 0;
        int count = 0;
        map.put(0, 1);
        for(int i = 0; i < nums.length; i++){
            currSum += nums[i];
            int need = currSum - k;
            if(map.containsKey(need)){
                count += map.get(need);
            }
            map.put(currSum, map.getOrDefault(currSum, 0) + 1);
        }
        return count;
    }
}