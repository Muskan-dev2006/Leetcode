class Solution {
    List<List<Integer>>sol = new ArrayList<>();
    public void solve(int []nums, int i, int n){
        ArrayList<Integer>ans = new ArrayList<>();
        if(i == n){
            for(int num : nums){
                ans.add(num);
            }
            sol.add(new ArrayList<>(ans));
            return;
        }

        for(int j = i; j<n; j++){
            swap(nums,j,i);
            solve(nums,i+1,n);
            swap(nums,j,i);
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        int n = nums.length;
        solve(nums,0,n);
        return sol;
    }
    public void swap(int []nums, int i, int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}