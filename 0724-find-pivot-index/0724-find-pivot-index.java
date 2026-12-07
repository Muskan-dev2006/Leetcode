class Solution {
    public int pivotIndex(int[] nums) {
        int prefix = 0;
        int totalsum = 0;
        int n = nums.length;
        
        for(int i=0; i<n; i++){
            totalsum += nums[i];
        }

        for(int i=0; i<n; i++){
            int rightsum = totalsum - prefix - nums[i];
            if(rightsum == prefix){
                return i;
            }
            prefix += nums[i];
        }
        return -1;
    }
}