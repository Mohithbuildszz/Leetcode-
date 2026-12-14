class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int n = nums.length;
        int total = 0;
        for(int abc:nums){
            total += abc;
        }
        int maxii = nums[0];
        int minii = nums[0];
        int max = 0;
        int min = 0;
        for(int i=0;i<n;i++){
           max = Math.max(nums[i],max+nums[i]);
           maxii = Math.max(maxii,max);
    
             min = Math.min(nums[i],min+nums[i]);
           minii = Math.min(minii,min);
        }
        if(maxii < 0){
            return maxii;
        }
            return Math.max(maxii,total-minii);
    }
}