class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0; i < nums.length; i++){
            set.add(nums[i]);
        }
        int maxlen = 0;
        for(int id: set){
            if(!set.contains(id - 1)){
                int curr = id;
                int len = 1;
                while(set.contains(curr + 1)){
                    curr++;
                    len++;
                   
                }
                 maxlen = Math.max(maxlen, len);
            }
        }
        return maxlen;
    }
}