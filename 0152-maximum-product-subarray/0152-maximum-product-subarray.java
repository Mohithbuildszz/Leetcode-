class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int arr = nums[0];
        int maxi = nums[0];
        int ans=nums[0];
        for(int i=1;i<n;i++){
            int oldmax = arr;
            int oldmin = maxi;
            arr = Math.max(nums[i],Math.max(nums[i] * oldmax,nums[i] * oldmin));
            maxi = Math.min(nums[i],Math.min(nums[i] * oldmax,nums[i] * oldmin));
            ans = Math.max(ans,arr);
        }
        return ans;
    }
}