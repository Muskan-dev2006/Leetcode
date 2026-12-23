class Solution {
    public void solve(int []nums, List<Integer>ans, int i, int n){
        sol.add(new ArrayList<>(ans));
        if(i == n){
            return;
        }

        for(int idx =  i; idx<n; idx++){
            if(idx > i&& nums[idx] == nums[idx-1]){
                continue;
            }
            ans.add(nums[idx]);
            solve(nums,ans,idx + 1,n);
            ans.remove(ans.size()-1);
        }
    }
    List<List<Integer>>sol = new ArrayList<>();
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        List<Integer>ans = new ArrayList<>();
        solve(nums,ans,0,n);
        return sol;
    }
}