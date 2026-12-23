class Solution {
    List<List<Integer>>sol= new ArrayList<>();
    public void solve(int []nums, List<Integer>ans, int target, int i, int n){
        if(target == 0){
            sol.add(new ArrayList<>(ans));
            return;
        }
        if(target < 0){
            return;
        }
        for(int j=i; j<n; j++){
            if( j>i && nums[j] == nums[j-1]) continue;
            ans.add(nums[j]);
            solve(nums,ans,target-nums[j],j+1,n);
            ans.remove(ans.size()-1);
        }
    }
    public List<List<Integer>> combinationSum2(int[] nums, int target) {
        int n = nums.length;
        Arrays.sort(nums);
        List<Integer>ans = new ArrayList<>();
        solve(nums,ans,target,0,n);
        return sol;
    }
}