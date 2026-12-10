class Solution {
    public void solve(int i, int sum, int target, int[] candidates,List<Integer> curr,  List<List<Integer>> ans){
        
        if(sum == target){
            ans.add(new ArrayList<>(curr));
            return;
        } 
        if(i == candidates.length || sum > target) return;
    

        //not take
        solve(i + 1, sum, target, candidates, curr, ans);

        //take
        curr.add(candidates[i]);
        solve(i, sum + candidates[i], target, candidates, curr, ans);
        curr.remove(curr.size() - 1);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        solve(0, 0, target, candidates,curr, ans);
        return ans;
    }
}