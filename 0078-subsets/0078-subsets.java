class Solution {
    public void solve(int []nums, List<Integer>ans, int i, int n){
        if(i == n){
            sol.add(new ArrayList<>(ans));
            return;
        }
        ans.add(nums[i]);
        solve(nums,ans,i+1,n);
        ans.remove(ans.size()-1);
        solve(nums,ans,i+1,n);
    }
    List<List<Integer>>sol = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        int n = nums.length;
        List<Integer>ans = new ArrayList<>();
        solve(nums,ans,0,n);
        return sol;
    }
}