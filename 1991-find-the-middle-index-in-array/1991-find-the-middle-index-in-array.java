class Solution {
    public int findMiddleIndex(int[] nums) {
        int n = nums.length;
        int prefix = 0;
        int totalsum = 0;
        for(int i=0; i<n; i++){
            totalsum += nums[i];
        }

        for(int i=0; i<n; i++){
            int rightsum = totalsum - prefix -nums[i];
            if(rightsum == prefix){
                return i;
            }
            prefix += nums[i];
        }
        return -1;
    }
}