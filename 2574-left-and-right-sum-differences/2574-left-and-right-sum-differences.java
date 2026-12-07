class Solution {
    public int[] leftRightDifference(int[] nums) {
        int n = nums.length;
        int []ans = new int[n];
        int totalsum = 0;
        for(int i=0; i<n; i++){
            totalsum += nums[i];
        }
        int prefix = 0;
        for(int i=0; i<n; i++){
            int rightsum = totalsum - prefix - nums[i];
            ans[i] = Math.abs(rightsum - prefix);
            prefix += nums[i];
        }
        return ans;
    }
}