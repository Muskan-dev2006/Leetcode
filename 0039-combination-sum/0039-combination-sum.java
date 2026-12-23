class Solution {
    List<List<Integer>>sol = new ArrayList<>();
    public void solve(int []nums, List<Integer>ans, int i, int target, int n){
        if(target == 0){
            sol.add(new ArrayList<>(ans));
            return;
        }
        if(target < 0){
            return;
        }
        for(int j=i; j<n; j++){
            ans.add(nums[j]);
            solve(nums,ans,j,target-nums[j],n);
            ans.remove(ans.size()-1);
        }
    }
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<Integer>ans = new ArrayList<>();
        int n = nums.length;
        solve(nums,ans,0,target,n);
        return sol;
    }
}