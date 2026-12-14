class Solution {
    public int maxSubArray(int[] nums) {
        int n  = nums.length;
        int arr = nums[0];
        int maxans = nums[0];
        for(int i=1;i<n;i++){
            arr = Math.max(nums[i],arr+nums[i]);
            maxans = Math.max(arr,maxans);
        }
        return maxans;
    }
}